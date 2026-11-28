package com.example.aiinteriordesign.data;

import com.google.firebase.firestore.Exclude;
import com.google.firebase.firestore.IgnoreExtraProperties;
import com.google.firebase.firestore.PropertyName;

import java.io.Serializable;
import java.util.Objects;

/**
 * Canonical Domain Entity representing a persisted or displayable AI Interior Design.
 * <p>
 * This entity is authored and maintained exclusively by Part 4 (Dildar Ali - BSCS-24F-0213).
 * It represents an immutable snapshot of an interior space transformation saved to
 * Google Cloud Firestore at the user-specific path:
 * {@code users/{uid}/designs/{designId}}.
 * </p>
 * <p>
 * <b>Authoritative Schema Compliance:</b>
 * Complies strictly with SRS v1.2 (§6.2, FR-SAVE-002), SDS v1.0 (§4.10, §6.1), and
 * Project Work Division (Part 4). All 10 confirmed core fields are mapped.
 * The primary timestamp attribute is {@code createdAt} (Unix epoch milliseconds).
 * Backward-compatibility aliases for {@code timestamp} and optional {@code title}
 * are provided to bridge illustrative API schemas without schema mutation.
 * </p>
 */
@IgnoreExtraProperties
public class Design implements Serializable {

    private static final long serialVersionUID = 1L;

    // --- 10 Authoritative Schema Fields (SRS v1.2 §6.2 / SDS v1.0 §4.10) ---
    private String id;
    private String userId;
    private String originalImagePath;
    private String generatedImagePath;
    private String roomType;
    private String style;
    private String colors;
    private String prompt;
    private boolean isFavorite;
    private long createdAt;

    // --- Optional / UI Convenience Field ---
    private String title;

    /**
     * Mandatory public zero-argument constructor required by Google Cloud Firestore
     * for automatic object deserialization via {@code DocumentSnapshot.toObject(Design.class)}.
     */
    public Design() {
        // Default constructor initializes safe defaults
        this.isFavorite = false;
        this.createdAt = System.currentTimeMillis();
    }

    /**
     * Authoritative 10-field parameterized constructor strictly matching SRS v1.2 §6.2.
     *
     * @param id                 Unique design UUID (the Firestore document key)
     * @param userId             Firebase Authentication UID of the owner
     * @param originalImagePath  Local absolute filesystem path to original source photo
     * @param generatedImagePath Local absolute filesystem path to persisted generated image
     * @param roomType           Selected room category (e.g. "Living Room", "Bedroom")
     * @param style              Selected aesthetic style (e.g. "Modern", "Minimalist")
     * @param colors             Color palette description or comma-separated colors
     * @param prompt             Complete AI prompt string compiled by PromptBuilder
     * @param isFavorite         Bookmark status flag (defaults to false for newly saved designs)
     * @param createdAt          Creation timestamp in milliseconds since Unix epoch
     */
    public Design(String id, String userId, String originalImagePath, String generatedImagePath,
                  String roomType, String style, String colors, String prompt,
                  boolean isFavorite, long createdAt) {
        this.id = id;
        this.userId = userId;
        this.originalImagePath = originalImagePath;
        this.generatedImagePath = generatedImagePath;
        this.roomType = roomType;
        this.style = style;
        this.colors = colors;
        this.prompt = prompt;
        this.isFavorite = isFavorite;
        this.createdAt = createdAt > 0 ? createdAt : System.currentTimeMillis();
        this.title = buildDefaultTitle(style, roomType);
    }

    /**
     * Extended 11-field constructor supporting optional custom title.
     */
    public Design(String id, String userId, String title, String originalImagePath,
                  String generatedImagePath, String roomType, String style,
                  String colors, String prompt, boolean isFavorite, long createdAt) {
        this(id, userId, originalImagePath, generatedImagePath, roomType, style, colors, prompt, isFavorite, createdAt);
        this.title = (title != null && !title.trim().isEmpty()) ? title.trim() : buildDefaultTitle(style, roomType);
    }

    // =========================================================================
    // Getters and Setters (Firestore JavaBean convention)
    // =========================================================================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getOriginalImagePath() {
        return originalImagePath;
    }

    public void setOriginalImagePath(String originalImagePath) {
        this.originalImagePath = originalImagePath;
    }

    public String getGeneratedImagePath() {
        return generatedImagePath;
    }

    public void setGeneratedImagePath(String generatedImagePath) {
        this.generatedImagePath = generatedImagePath;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public String getColors() {
        return colors;
    }

    public void setColors(String colors) {
        this.colors = colors;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    @PropertyName("isFavorite")
    public boolean isFavorite() {
        return isFavorite;
    }

    @PropertyName("isFavorite")
    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    /**
     * Authoritative schema timestamp getter matching SRS v1.2 and SDS v1.0.
     */
    @PropertyName("createdAt")
    public long getCreatedAt() {
        return createdAt;
    }

    /**
     * Authoritative schema timestamp setter matching SRS v1.2 and SDS v1.0.
     */
    @PropertyName("createdAt")
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    // =========================================================================
    // Compatibility Aliases & Derived Properties
    // =========================================================================

    /**
     * Interoperability getter for API Documentation v1.0 illustrative schemas.
     * Excluded from Firestore serialization to prevent duplicate 'timestamp' property.
     */
    @Exclude
    public long getTimestamp() {
        return createdAt;
    }

    /**
     * Interoperability setter accepting 'timestamp' if present in incoming Firestore documents.
     */
    @PropertyName("timestamp")
    public void setTimestamp(long timestamp) {
        this.createdAt = timestamp;
    }

    /**
     * Returns the design title. If null, generates a clean default from style and room type.
     */
    public String getTitle() {
        if (title != null && !title.trim().isEmpty()) {
            return title;
        }
        return buildDefaultTitle(style, roomType);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    private static String buildDefaultTitle(String style, String roomType) {
        String s = (style != null && !style.trim().isEmpty()) ? style.trim() : "Custom";
        String r = (roomType != null && !roomType.trim().isEmpty()) ? roomType.trim() : "Design";
        return s + " " + r;
    }

    // =========================================================================
    // Object Overrides: equals, hashCode, toString
    // =========================================================================

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Design design = (Design) o;
        return isFavorite == design.isFavorite &&
                createdAt == design.createdAt &&
                Objects.equals(id, design.id) &&
                Objects.equals(userId, design.userId) &&
                Objects.equals(originalImagePath, design.originalImagePath) &&
                Objects.equals(generatedImagePath, design.generatedImagePath) &&
                Objects.equals(roomType, design.roomType) &&
                Objects.equals(style, design.style) &&
                Objects.equals(colors, design.colors) &&
                Objects.equals(prompt, design.prompt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, originalImagePath, generatedImagePath, roomType, style, colors, prompt, isFavorite, createdAt);
    }

    @Override
    public String toString() {
        return "Design{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", title='" + getTitle() + '\'' +
                ", roomType='" + roomType + '\'' +
                ", style='" + style + '\'' +
                ", colors='" + colors + '\'' +
                ", originalImagePath='" + originalImagePath + '\'' +
                ", generatedImagePath='" + generatedImagePath + '\'' +
                ", prompt='" + (prompt != null ? (prompt.length() > 30 ? prompt.substring(0, 30) + "..." : prompt) : "null") + '\'' +
                ", isFavorite=" + isFavorite +
                ", createdAt=" + createdAt +
                '}';
    }
}
