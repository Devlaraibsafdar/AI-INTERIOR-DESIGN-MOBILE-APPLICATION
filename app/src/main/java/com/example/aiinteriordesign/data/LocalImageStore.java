package com.example.aiinteriordesign.data;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Local Storage and MediaStore Export Engine for the AI Interior Design application.
 * <p>
 * This class is authored and maintained exclusively by Part 4 (Dildar Ali - BSCS-24F-0213).
 * It manages:
 * <ol>
 *     <li>Permanent internal disk storage under {@code context.getFilesDir() + "/designs/"}.</li>
 *     <li>Asynchronous file promotion from cache to permanent storage with atomic copy and safe cleanup.</li>
 *     <li>Public gallery export via Android MediaStore (Scoped Storage on API 29+, legacy fallback on API 26-28).</li>
 *     <li>Path-traversal safe image file inspection and deletion.</li>
 * </ol>
 * </p>
 * <p>
 * <b>Threading Guarantee:</b> All disk I/O, byte streaming, and MediaStore mutations execute strictly
 * on a dedicated background {@link ExecutorService}. All callbacks are guaranteed to be delivered on
 * the Android Main Thread (Looper.getMainLooper()), protected by single-invocation guards.
 * </p>
 */
public final class LocalImageStore {

    /** Sub-directory name under internal filesDir where permanent designs are persisted. */
    public static final String DESIGNS_DIR_NAME = "designs";

    /** Album name under public Pictures directory for exported designs. */
    public static final String GALLERY_ALBUM_NAME = "AIInteriorDesign";

    /**
     * Dedicated background thread pool for all disk I/O and compression operations.
     * Prevents blocking the Android Main/UI thread and avoids ANR dialogs.
     */
    private static ExecutorService diskExecutor = createExecutor();

    private static ExecutorService createExecutor() {
        return Executors.newFixedThreadPool(2, new ThreadFactory() {
            private final AtomicInteger threadIndex = new AtomicInteger(1);

            @Override
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "local-image-store-worker-" + threadIndex.getAndIncrement());
                thread.setDaemon(true);
                thread.setPriority(Thread.NORM_PRIORITY - 1);
                return thread;
            }
        });
    }

    private static synchronized ExecutorService getExecutor() {
        if (diskExecutor == null || diskExecutor.isShutdown() || diskExecutor.isTerminated()) {
            diskExecutor = createExecutor();
        }
        return diskExecutor;
    }

    /** Private constructor to prevent instantiation of utility class. */
    private LocalImageStore() {}

    // =========================================================================
    // Callback Interface
    // =========================================================================

    /**
     * Generic asynchronous completion callback for storage operations.
     * Guaranteed to be invoked exactly once on the Android Main Thread.
     *
     * @param <T> Result payload type (e.g. String absolute path or Uri)
     */
    public interface StorageCallback<T> {
        /**
         * Invoked on the Main Thread when the storage operation completes successfully.
         *
         * @param result Result payload (e.g. permanent file path or MediaStore content URI)
         */
        void onSuccess(T result);

        /**
         * Invoked on the Main Thread if an error occurs during the storage operation.
         *
         * @param exception Descriptive exception detailing the failure cause
         */
        void onError(Exception exception);
    }

    /**
     * Wraps a client callback with an atomic single-invocation guard and posts delivery
     * to the Android Main Looper.
     */
    private static <T> StorageCallback<T> wrapCallback(final StorageCallback<T> clientCallback) {
        if (clientCallback == null) {
            return new StorageCallback<T>() {
                @Override public void onSuccess(T result) {}
                @Override public void onError(Exception exception) {}
            };
        }

        final Handler mainHandler = new Handler(Looper.getMainLooper());
        final AtomicBoolean hasExecuted = new AtomicBoolean(false);

        return new StorageCallback<T>() {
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
    // Permanent Internal Image Storage
    // =========================================================================

    /**
     * Persists a transient generated image file from temporary cache into the app-private
     * permanent directory ({@code context.getFilesDir() + "/designs/"}).
     * <p>
     * <b>Operational Guarantees:</b>
     * <ul>
     *     <li>The source image file is validated for existence, readability, and non-zero length.</li>
     *     <li>The source image is preserved intact; it is <b>never</b> deleted or mutated.</li>
     *     <li>The destination file is assigned a collision-safe UUID filename.</li>
     *     <li>Copying uses a temporary {@code .part} buffer; if any error occurs, partial files
     *         are cleanly purged before failure callback delivery.</li>
     *     <li>Executes asynchronously on a background worker; delivers result on Main Thread.</li>
     * </ul>
     * </p>
     *
     * @param context  Android Context (application context is safely extracted)
     * @param tempPath Absolute path to the source image file (e.g. in cacheDir)
     * @param callback Completion callback delivering final permanent path or failure exception
     */
    public static void persistGeneratedImage(final Context context, final String tempPath,
                                             final StorageCallback<String> callback) {
        final StorageCallback<String> safeCallback = wrapCallback(callback);

        if (context == null) {
            safeCallback.onError(new IllegalArgumentException("Context must not be null."));
            return;
        }

        if (tempPath == null || tempPath.trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Source image path must not be null or empty."));
            return;
        }

        final Context appContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;

        getExecutor().execute(() -> {
            File tempPartFile = null;
            File finalTargetFile = null;

            try {
                final File sourceFile = new File(tempPath);
                if (!sourceFile.exists()) {
                    throw new IOException("Source image file does not exist: " + tempPath);
                }
                if (!sourceFile.isFile() || !sourceFile.canRead()) {
                    throw new IOException("Source image file is not a readable file: " + tempPath);
                }
                if (sourceFile.length() == 0) {
                    throw new IOException("Source image file has 0 bytes: " + tempPath);
                }

                // Ensure permanent designs directory exists
                final File designsDir = new File(appContext.getFilesDir(), DESIGNS_DIR_NAME);
                if (!designsDir.exists() && !designsDir.mkdirs()) {
                    throw new IOException("Failed to create permanent designs directory: " + designsDir.getAbsolutePath());
                }

                // Generate collision-safe filename
                final String uniqueSuffix = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
                final String fileName = "des_" + System.currentTimeMillis() + "_" + uniqueSuffix + ".jpg";
                finalTargetFile = new File(designsDir, fileName);
                tempPartFile = new File(designsDir, fileName + ".part");

                // Stream copy with 8KB buffer
                try (InputStream in = new FileInputStream(sourceFile);
                     FileOutputStream out = new FileOutputStream(tempPartFile)) {
                    byte[] buffer = new byte[8192];
                    int bytesRead;
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                    out.flush();
                    try {
                        out.getFD().sync();
                    } catch (Exception ignored) {
                        // File descriptor sync fallback
                    }
                }

                // Atomically rename .part file to final destination
                if (!tempPartFile.renameTo(finalTargetFile)) {
                    // Fallback rename attempt
                    if (!tempPartFile.exists() || !finalTargetFile.exists()) {
                        throw new IOException("Atomic rename from temporary buffer to destination failed.");
                    }
                }

                // Validate destination integrity
                if (!finalTargetFile.exists() || finalTargetFile.length() == 0) {
                    throw new IOException("Destination file verification failed (empty or missing).");
                }

                safeCallback.onSuccess(finalTargetFile.getAbsolutePath());

            } catch (Exception e) {
                // Ensure no partial/corrupt files remain on disk
                if (tempPartFile != null && tempPartFile.exists()) {
                    tempPartFile.delete();
                }
                if (finalTargetFile != null && finalTargetFile.exists()) {
                    finalTargetFile.delete();
                }
                safeCallback.onError(e);
            }
        });
    }

    // =========================================================================
    // Public Gallery Export via MediaStore
    // =========================================================================

    /**
     * Exports a locally stored design image into the public Android device Gallery.
     * <p>
     * <b>Android Compatibility & Permission Model:</b>
     * <ul>
     *     <li><b>Android 10+ (API 29+):</b> Utilizes modern Scoped Storage via {@link MediaStore.Images.Media}
     *         with {@code RELATIVE_PATH = "Pictures/AIInteriorDesign"} and {@code IS_PENDING}.
     *         Zero runtime storage permissions required.</li>
     *     <li><b>Android 8.0 - 9.0 (API 26-28):</b> Writes to MediaStore. Calling Activity must verify
     *         and request {@code Manifest.permission.WRITE_EXTERNAL_STORAGE} prior to invocation.</li>
     *     <li>If write stream fails at any point, the incomplete/corrupt MediaStore entry is
     *         immediately purged via {@link ContentResolver#delete}.</li>
     * </ul>
     * </p>
     *
     * @param context  Android Context
     * @param path     Absolute filesystem path of the image to export
     * @param title    User-facing title or description for the image metadata
     * @param callback Completion callback delivering public MediaStore Uri or failure exception
     */
    public static void exportToGallery(final Context context, final String path, final String title,
                                       final StorageCallback<Uri> callback) {
        final StorageCallback<Uri> safeCallback = wrapCallback(callback);

        if (context == null) {
            safeCallback.onError(new IllegalArgumentException("Context must not be null."));
            return;
        }

        if (path == null || path.trim().isEmpty()) {
            safeCallback.onError(new IllegalArgumentException("Source image path must not be null or empty."));
            return;
        }

        final Context appContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;

        getExecutor().execute(() -> {
            Uri insertedUri = null;
            ContentResolver resolver = null;

            try {
                final File sourceFile = new File(path);
                if (!sourceFile.exists() || !sourceFile.isFile() || !sourceFile.canRead() || sourceFile.length() == 0) {
                    throw new IOException("Source image file does not exist, is unreadable, or is empty: " + path);
                }

                resolver = appContext.getContentResolver();
                if (resolver == null) {
                    throw new IOException("ContentResolver is unavailable.");
                }

                final String cleanTitle = (title != null && !title.trim().isEmpty()) ? title.trim() : "AI Interior Design";
                final String uniqueId = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
                final String displayName = "AI_Design_" + System.currentTimeMillis() + "_" + uniqueId + ".jpg";

                final ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, displayName);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
                values.put(MediaStore.Images.Media.DESCRIPTION, cleanTitle);

                final boolean isApi29Plus = Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q;

                if (isApi29Plus) {
                    values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/" + GALLERY_ALBUM_NAME);
                    values.put(MediaStore.Images.Media.IS_PENDING, 1);
                }

                insertedUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                if (insertedUri == null) {
                    throw new IOException("Failed to create MediaStore entry. Verify storage permissions on API < 29.");
                }

                // Write stream to MediaStore
                try (InputStream in = new FileInputStream(sourceFile);
                     OutputStream out = resolver.openOutputStream(insertedUri)) {
                    if (out == null) {
                        throw new IOException("Failed to open output stream for MediaStore URI: " + insertedUri);
                    }
                    byte[] buffer = new byte[8192];
                    int bytesRead;
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                    out.flush();
                }

                // Publish item by clearing IS_PENDING on API 29+
                if (isApi29Plus) {
                    ContentValues publishValues = new ContentValues();
                    publishValues.put(MediaStore.Images.Media.IS_PENDING, 0);
                    resolver.update(insertedUri, publishValues, null, null);
                }

                safeCallback.onSuccess(insertedUri);

            } catch (Exception e) {
                // Purge incomplete / corrupt entry from MediaStore if created
                if (insertedUri != null && resolver != null) {
                    try {
                        resolver.delete(insertedUri, null, null);
                    } catch (Exception ignored) {
                        // Purge attempt fallback
                    }
                }
                safeCallback.onError(e);
            }
        });
    }

    // =========================================================================
    // Supporting Utility Methods & Path-Traversal Safety
    // =========================================================================

    /**
     * Checks whether an image file exists at the given path and resides strictly within
     * the application's permanent {@code designs} directory.
     *
     * @param context Android context
     * @param path    Filesystem path to inspect
     * @return {@code true} if file exists, is non-empty, and resides in {@code designs/}
     */
    public static boolean isImageStored(final Context context, final String path) {
        if (context == null || path == null || path.trim().isEmpty()) {
            return false;
        }

        try {
            final File designsDir = getDesignsDirectory(context).getCanonicalFile();
            final File targetFile = new File(path).getCanonicalFile();

            return targetFile.getPath().startsWith(designsDir.getPath()) &&
                   targetFile.exists() &&
                   targetFile.isFile() &&
                   targetFile.length() > 0;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Safely deletes a specific design image file from internal storage.
     * <p>
     * <b>Path-Traversal Protection:</b>
     * Resolves canonical paths to strictly ensure that the target file resides
     * within the designated {@code designs/} directory. Refuses deletion and returns
     * {@code false} if any attempt is made to delete files outside this sandbox
     * (e.g. via relative traversal {@code ../}).
     * </p>
     *
     * @param context Android context
     * @param path    Path to the design image to delete
     * @return {@code true} if deletion succeeded; {@code false} if path is invalid,
     *         file does not exist, or path is outside the designated directory.
     */
    public static boolean deleteStoredImage(final Context context, final String path) {
        if (context == null || path == null || path.trim().isEmpty()) {
            return false;
        }

        try {
            final File designsDir = getDesignsDirectory(context).getCanonicalFile();
            final File targetFile = new File(path).getCanonicalFile();

            // Strict sandbox boundary check
            if (!targetFile.getPath().startsWith(designsDir.getPath())) {
                return false;
            }

            return targetFile.exists() && targetFile.delete();
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Returns the canonical {@link File} handle representing the permanent designs directory.
     *
     * @param context Android context
     * @return Directory file handle: {@code context.getFilesDir()/designs}
     */
    public static File getDesignsDirectory(final Context context) {
        Objects.requireNonNull(context, "Context cannot be null");
        return new File(context.getFilesDir(), DESIGNS_DIR_NAME);
    }

    /**
     * Counts the total number of valid saved design image files currently stored on disk.
     *
     * @param context Android context
     * @return Number of JPEG image files in {@code designs/} directory
     */
    public static int getStoredDesignsCount(final Context context) {
        final File designsDir = getDesignsDirectory(context);
        if (!designsDir.exists() || !designsDir.isDirectory()) {
            return 0;
        }

        final File[] files = designsDir.listFiles((dir, name) -> name.endsWith(".jpg"));
        return files != null ? files.length : 0;
    }

    /**
     * Shuts down the background disk executor service.
     * Primarily utilized during unit test cleanup or application process termination.
     */
    public static void shutdownExecutor() {
        if (!diskExecutor.isShutdown()) {
            diskExecutor.shutdown();
        }
    }
}
