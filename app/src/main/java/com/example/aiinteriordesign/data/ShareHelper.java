package com.example.aiinteriordesign.data;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Utility helper for packaging and securely sharing interior design concepts via the Android Sharesheet.
 * <p>
 * Authored by: <b>Laraib Safdar (BSCS-24F-0193)</b> - Part 4 Sharing Subsystem.
 * </p>
 * <p>
 * <b>Architecture & Security Constraints:</b>
 * <ul>
 *     <li>Exposes images exclusively via secure {@code content://} URIs backed by {@link FileProvider}.</li>
 *     <li><b>Security Invariant:</b> Never exposes raw {@code file://} URIs (protecting against {@code FileUriExposedException}).</li>
 *     <li>Grants temporary, read-only access ({@link Intent#FLAG_GRANT_READ_URI_PERMISSION}) to the target app.</li>
 *     <li>Does not duplicate or copy image files to public storage for sharing.</li>
 *     <li>Does not alter or delete the underlying image file during or after sharing.</li>
 * </ul>
 * </p>
 */
public final class ShareHelper {

    private static final String TAG = "ShareHelper";
    private static final String FILE_PROVIDER_SUFFIX = ".fileprovider";
    private static final String DEFAULT_AUTHORITY = "com.example.aiinteriordesign.fileprovider";
    private static final String DEFAULT_CHOOSER_TITLE = "Share Design via";
    private static final String MIME_TYPE_JPEG = "image/jpeg";
    private static final String MIME_TYPE_PNG = "image/png";

    /**
     * Completion callback interface for share intent preparation and dispatch.
     */
    public interface ShareCallback {
        void onSuccess();
        void onError(Exception exception);
    }

    private ShareHelper() {
        // Prevent direct instantiation of utility class
    }

    /**
     * Shares a generated design image via the Android system Sharesheet (fire-and-forget).
     *
     * @param context   Application or Activity context
     * @param imagePath Absolute filesystem path of the design image
     * @param title     Descriptive title for email subjects or sharing previews
     */
    public static void shareDesignImage(@NonNull final Context context,
                                        @NonNull final String imagePath,
                                        @Nullable final String title) {
        shareDesignImage(context, imagePath, title, null);
    }

    /**
     * Shares a generated design image via the Android system Sharesheet with callback reporting.
     *
     * @param context   Application or Activity context
     * @param imagePath Absolute filesystem path of the design image
     * @param title     Descriptive title for email subjects or sharing previews
     * @param callback  Optional callback receiving success or failure exception
     */
    public static void shareDesignImage(@NonNull final Context context,
                                        @NonNull final String imagePath,
                                        @Nullable final String title,
                                        @Nullable final ShareCallback callback) {
        try {
            final Intent chooserIntent = createChooserIntent(context, imagePath, title);
            context.startActivity(chooserIntent);
            if (callback != null) {
                callback.onSuccess();
            }
        } catch (ActivityNotFoundException e) {
            Log.e(TAG, "No activity available to handle image share intent.", e);
            if (callback != null) {
                callback.onError(e);
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to share design image: " + e.getMessage(), e);
            if (callback != null) {
                callback.onError(e);
            }
        }
    }

    /**
     * Builds and validates the system Chooser intent for sharing the design image.
     *
     * @param context   Android context
     * @param imagePath Absolute local filesystem path
     * @param title     Design title
     * @return Fully configured system chooser Intent
     * @throws Exception If path is invalid, file missing/unreadable, or authority misconfigured
     */
    @NonNull
    public static Intent createChooserIntent(@NonNull final Context context,
                                             @NonNull final String imagePath,
                                             @Nullable final String title) throws Exception {
        final Intent shareIntent = createShareIntent(context, imagePath, title);
        final Intent chooser = Intent.createChooser(shareIntent, DEFAULT_CHOOSER_TITLE);

        // Add FLAG_ACTIVITY_NEW_TASK if context is not an Activity (e.g. Service or ApplicationContext)
        if (!(context instanceof Activity)) {
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }

        return chooser;
    }

    /**
     * Constructs and returns the core ACTION_SEND Intent with explicit content URI and permissions.
     *
     * @param context   Android context
     * @param imagePath Absolute local filesystem path
     * @param title     Design title
     * @return Validated ACTION_SEND Intent
     * @throws IllegalArgumentException If context or imagePath is null/empty
     * @throws FileNotFoundException    If image file does not exist on disk
     * @throws IOException              If image file exists but is unreadable
     * @throws SecurityException        If content URI fails the secure scheme invariant
     */
    @NonNull
    public static Intent createShareIntent(@NonNull final Context context,
                                           @NonNull final String imagePath,
                                           @Nullable final String title) throws Exception {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        if (imagePath == null || imagePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Image path must not be null or empty.");
        }

        final File imageFile = new File(imagePath);
        if (!imageFile.exists()) {
            throw new FileNotFoundException("Image file does not exist at path: " + imagePath);
        }
        if (!imageFile.canRead()) {
            throw new IOException("Image file cannot be read at path: " + imagePath);
        }

        // Dynamically derive authority from packageName to support debug/release variants
        String authority = DEFAULT_AUTHORITY;
        try {
            final String packageName = context.getPackageName();
            if (packageName != null && !packageName.trim().isEmpty()) {
                authority = packageName + FILE_PROVIDER_SUFFIX;
            }
        } catch (Exception ignored) {
            // Fallback to DEFAULT_AUTHORITY
        }

        // Convert local file to secure content:// URI via AndroidX FileProvider
        final Uri contentUri = FileProvider.getUriForFile(context, authority, imageFile);

        // Strict security invariant: verify content:// scheme (never allow raw file://)
        if (contentUri == null || !"content".equalsIgnoreCase(contentUri.getScheme())) {
            throw new SecurityException("Security violation: Refusing to share non-content URI: " + contentUri);
        }

        final String mimeType = resolveMimeType(imagePath);
        final String shareSubject = title != null && !title.trim().isEmpty()
                ? "AI Interior Design: " + title.trim()
                : "AI Interior Design Concept";
        final String shareBody = "Check out this transformed room concept created with AI Interior Design: "
                + (title != null ? title.trim() : "");

        final Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType(mimeType);
        shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, shareSubject);
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        return shareIntent;
    }

    /**
     * Resolves the explicit MIME type based on the file extension.
     */
    @NonNull
    public static String resolveMimeType(@Nullable final String filePath) {
        if (filePath != null) {
            final String lower = filePath.toLowerCase();
            if (lower.endsWith(".png")) {
                return MIME_TYPE_PNG;
            } else if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
                return MIME_TYPE_JPEG;
            }
        }
        return MIME_TYPE_JPEG;
    }
}
