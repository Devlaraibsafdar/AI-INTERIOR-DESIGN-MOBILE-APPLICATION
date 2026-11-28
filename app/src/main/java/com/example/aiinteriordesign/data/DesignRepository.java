package com.example.aiinteriordesign.data;

import android.os.Handler;
import android.os.Looper;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Cloud Firestore Persistence Repository for the AI Interior Design application.
 * <p>
 * This class is authored and maintained exclusively by Part 4 (Dildar Ali - BSCS-24F-0213).
 * It manages:
 * <ol>
 *     <li>User-isolated persistence of design metadata at {@code users/{uid}/designs/{designId}}.</li>
 *     <li>Strict identity and ownership validation matching current {@link FirebaseAuth} UID.</li>
 *     <li>Querying design history chronologically (newest first by {@code createdAt}).</li>
 *     <li>Filtered query retrieval of bookmarked favorite designs.</li>
 *     <li>Targeted field mutation (updating {@code isFavorite} without modifying ownership or other fields).</li>
 *     <li>Document deletion strictly isolated to the authenticated owner.</li>
 * </ol>
 * </p>
 * <p>
 * <b>Threading & Delivery Guarantee:</b> All Firestore tasks execute asynchronously on Google Cloud
 * worker threads. All callback invocations are guaranteed to be delivered on the Android Main Thread
 * (Looper.getMainLooper()), protected by single-invocation atomic guards.
 * </p>
 */
public class DesignRepository {

    public static final String USERS_COLLECTION = "users";
    public static final String DESIGNS_SUBCOLLECTION = "designs";

    private final FirebaseFirestore db;
    private final FirebaseAuth auth;

    /**
     * Generic asynchronous repository callback interface.
     * Guaranteed to be invoked at most once on the Android Main Thread.
     *
     * @param <T> Result payload type
     */
    public interface RepositoryCallback<T> {
        /**
         * Invoked on the Main Thread when the repository operation succeeds.
         *
         * @param result Result payload (e.g. Design list, single Design, or null for Void)
         */
        void onSuccess(T result);

        /**
         * Invoked on the Main Thread if an error occurs during the operation.
         *
         * @param exception Descriptive exception detailing the failure cause
         */
        void onError(Exception exception);
    }

    /**
     * Default constructor initializing production Firebase Firestore and Auth instances.
     * Configures offline local persistence caching by default.
     */
    public DesignRepository() {
        this(FirebaseFirestore.getInstance(), FirebaseAuth.getInstance());
    }

    /**
     * Dependency-injected constructor primarily utilized for unit testing and mock injection.
     *
     * @param db   Firestore database instance
     * @param auth Firebase authentication instance
     */
    public DesignRepository(FirebaseFirestore db, FirebaseAuth auth) {
        this.db = Objects.requireNonNull(db, "FirebaseFirestore instance cannot be null.");
        this.auth = Objects.requireNonNull(auth, "FirebaseAuth instance cannot be null.");

        // Ensure offline persistence is enabled
        FirebaseFirestoreSettings currentSettings = db.getFirestoreSettings();
        if (currentSettings == null || !currentSettings.isPersistenceEnabled()) {
            FirebaseFirestoreSettings settings = new FirebaseFirestoreSettings.Builder()
                    .setPersistenceEnabled(true)
                    .build();
            try {
                db.setFirestoreSettings(settings);
            } catch (Exception ignored) {
                // Settings can only be set before any other Firestore operations
            }
        }
    }

    /**
     * Resolves the current authenticated user's UID.
     *
     * @return Non-null, non-empty UID string
     * @throws IllegalStateException if user is not currently authenticated
     */
    private String getAuthenticatedUid() throws IllegalStateException {
        FirebaseUser currentUser = auth.getCurrentUser();
        if (currentUser == null || currentUser.getUid() == null || currentUser.getUid().trim().isEmpty()) {
            throw new IllegalStateException("Authentication required: user must be logged in to perform Firestore operations.");
        }
        return currentUser.getUid().trim();
    }

    /**
     * Resolves the canonical collection reference: {@code users/{uid}/designs}.
     *
     * @param uid Authenticated user UID
     * @return CollectionReference pointing to the user's designs sub-collection
     */
    private CollectionReference getDesignsCollection(String uid) {
        return db.collection(USERS_COLLECTION).document(uid).collection(DESIGNS_SUBCOLLECTION);
    }

    /**
     * Wraps a client callback with an atomic single-invocation guard and posts delivery
     * to the Android Main Looper.
     */
    private static <T> RepositoryCallback<T> wrapCallback(final RepositoryCallback<T> clientCallback) {
        if (clientCallback == null) {
            return new RepositoryCallback<T>() {
                @Override public void onSuccess(T result) {}
                @Override public void onError(Exception exception) {}
            };
        }

        final Handler mainHandler = new Handler(Looper.getMainLooper());
        final AtomicBoolean hasExecuted = new AtomicBoolean(false);

        return new RepositoryCallback<T>() {
            @Override
            public void onSuccess(final T result) {
                if (hasExecuted.compareAndSet(false, true)) {
                    mainHandler.post(() -> clientCallback.onSuccess(result));
                }
            }

            @Override
            public void onError(final Exception exception) {
                if (hasExecuted.compareAndSet(false, true)) {
                    mainHandler.post(() -> clientCallback.onError(exception));
                }
            }
        };
    }

    // =========================================================================
    // Core CRUD Operations
    // =========================================================================

    /**
     * Persists a newly saved design into Cloud Firestore at {@code users/{uid}/designs/{designId}}.
     * <p>
     * <b>Operational Pre-conditions & Invariants:</b>
     * <ul>
     *     <li>Requires an active authenticated Firebase user session.</li>
     *     <li>Verifies that {@code design.getUserId()} exactly matches the current token UID.</li>
     *     <li>Validates that all mandatory fields are populated.</li>
     *     <li>Uses {@code design.getId()} as the Firestore document ID.</li>
     *     <li><b>Explicit Save Only:</b> Never invoked automatically; requires explicit user action.</li>
     * </ul>
     * </p>
     *
     * @param design   Validated Design domain entity to persist
     * @param callback Completion callback delivering void success or failure exception
     */
    public void saveDesign(final Design design, final RepositoryCallback<Void> callback) {
        final RepositoryCallback<Void> safeCallback = wrapCallback(callback);

        if (design == null) {
            safeCallback.onError(new IllegalArgumentException("Design entity cannot be null."));
            return;
        }

        final String currentUid;
        try {
            currentUid = getAuthenticatedUid();
        } catch (IllegalStateException e) {
            safeCallback.onError(e);
            return;
        }

        // Strict Ownership Enforcement: UID in model must match authenticated UID
        if (design.getUserId() == null || !design.getUserId().equals(currentUid)) {
            safeCallback.onError(new SecurityException("Ownership validation failed: design userId does not match authenticated user UID."));
            return;
        }

        // Validate mandatory schema fields
        if (design.getId() == null || design.getId().trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Design ID cannot be null or empty."));
            return;
        }
        if (design.getOriginalImagePath() == null || design.getOriginalImagePath().trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Original image path cannot be null or empty."));
            return;
        }
        if (design.getGeneratedImagePath() == null || design.getGeneratedImagePath().trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Generated image path cannot be null or empty."));
            return;
        }
        if (design.getRoomType() == null || design.getRoomType().trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Room type cannot be null or empty."));
            return;
        }
        if (design.getStyle() == null || design.getStyle().trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Style cannot be null or empty."));
            return;
        }
        if (design.getPrompt() == null || design.getPrompt().trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Prompt cannot be null or empty."));
            return;
        }
        if (design.getCreatedAt() <= 0) {
            design.setCreatedAt(System.currentTimeMillis());
        }

        // Commit to Firestore: users/{uid}/designs/{designId}
        getDesignsCollection(currentUid).document(design.getId())
                .set(design)
                .addOnSuccessListener(aVoid -> safeCallback.onSuccess(null))
                .addOnFailureListener(safeCallback::onError);
    }

    /**
     * Retrieves all saved designs owned by the currently authenticated user,
     * sorted chronologically newest first (ordered by {@code createdAt} descending).
     *
     * @param callback Completion callback delivering the list of designs (empty list if none exist)
     */
    public void getDesigns(final RepositoryCallback<List<Design>> callback) {
        final RepositoryCallback<List<Design>> safeCallback = wrapCallback(callback);

        final String currentUid;
        try {
            currentUid = getAuthenticatedUid();
        } catch (IllegalStateException e) {
            safeCallback.onError(e);
            return;
        }

        getDesignsCollection(currentUid)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot == null || snapshot.isEmpty()) {
                        safeCallback.onSuccess(Collections.emptyList());
                        return;
                    }
                    List<Design> designs = snapshot.toObjects(Design.class);
                    safeCallback.onSuccess(designs != null ? designs : Collections.emptyList());
                })
                .addOnFailureListener(safeCallback::onError);
    }

    /**
     * Retrieves all saved designs marked as favorites ({@code isFavorite == true}) owned by the
     * currently authenticated user, sorted newest first (ordered by {@code createdAt} descending).
     *
     * @param callback Completion callback delivering the filtered list of favorite designs
     */
    public void getFavorites(final RepositoryCallback<List<Design>> callback) {
        final RepositoryCallback<List<Design>> safeCallback = wrapCallback(callback);

        final String currentUid;
        try {
            currentUid = getAuthenticatedUid();
        } catch (IllegalStateException e) {
            safeCallback.onError(e);
            return;
        }

        getDesignsCollection(currentUid)
                .whereEqualTo("isFavorite", true)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot == null || snapshot.isEmpty()) {
                        safeCallback.onSuccess(Collections.emptyList());
                        return;
                    }
                    List<Design> favorites = snapshot.toObjects(Design.class);
                    safeCallback.onSuccess(favorites != null ? favorites : Collections.emptyList());
                })
                .addOnFailureListener(safeCallback::onError);
    }

    /**
     * Updates only the {@code isFavorite} bookmark status of a specific design document.
     * <p>
     * <b>Security Invariant:</b> Modifies exclusively the {@code isFavorite} boolean attribute.
     * Leaves user ownership, timestamps, and design metadata completely unaltered, complying
     * strictly with the Firestore security rule update restriction.
     * </p>
     *
     * @param designId   Unique ID of the design document to update
     * @param isFavorite Target favorite state
     * @param callback   Completion callback
     */
    public void updateFavorite(final String designId, final boolean isFavorite,
                               final RepositoryCallback<Void> callback) {
        final RepositoryCallback<Void> safeCallback = wrapCallback(callback);

        if (designId == null || designId.trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Design ID cannot be null or empty."));
            return;
        }

        final String currentUid;
        try {
            currentUid = getAuthenticatedUid();
        } catch (IllegalStateException e) {
            safeCallback.onError(e);
            return;
        }

        getDesignsCollection(currentUid).document(designId.trim())
                .update("isFavorite", isFavorite)
                .addOnSuccessListener(aVoid -> safeCallback.onSuccess(null))
                .addOnFailureListener(safeCallback::onError);
    }

    /**
     * Fetches a single design document by its unique ID for detailed inspection.
     *
     * @param designId Unique ID of the design to retrieve
     * @param callback Completion callback delivering the Design entity or NoSuchElementException
     */
    public void getDesign(final String designId, final RepositoryCallback<Design> callback) {
        final RepositoryCallback<Design> safeCallback = wrapCallback(callback);

        if (designId == null || designId.trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Design ID cannot be null or empty."));
            return;
        }

        final String currentUid;
        try {
            currentUid = getAuthenticatedUid();
        } catch (IllegalStateException e) {
            safeCallback.onError(e);
            return;
        }

        getDesignsCollection(currentUid).document(designId.trim())
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot == null || !snapshot.exists()) {
                        safeCallback.onError(new NoSuchElementException("Design document does not exist: " + designId));
                        return;
                    }
                    Design design = snapshot.toObject(Design.class);
                    safeCallback.onSuccess(design);
                })
                .addOnFailureListener(safeCallback::onError);
    }

    /**
     * Permanently deletes a design document from the user's Firestore sub-collection.
     * <p>
     * <b>Coordination Invariant:</b> This method removes <b>only</b> the Firestore database document.
     * It deliberately does <b>not</b> delete local image files directly, allowing the calling Activity
     * or ViewModel to coordinate two-phase atomic cleanup with {@code LocalImageStore.deleteStoredImage()}.
     * </p>
     *
     * @param designId Unique ID of the design document to delete
     * @param callback Completion callback delivering void success or failure exception
     */
    public void deleteDesign(final String designId, final RepositoryCallback<Void> callback) {
        final RepositoryCallback<Void> safeCallback = wrapCallback(callback);

        if (designId == null || designId.trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Design ID cannot be null or empty."));
            return;
        }

        final String currentUid;
        try {
            currentUid = getAuthenticatedUid();
        } catch (IllegalStateException e) {
            safeCallback.onError(e);
            return;
        }

        getDesignsCollection(currentUid).document(designId.trim())
                .delete()
                .addOnSuccessListener(aVoid -> safeCallback.onSuccess(null))
                .addOnFailureListener(safeCallback::onError);
    }
}
