package com.example.aiinteriordesign.history;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.aiinteriordesign.R;
import com.example.aiinteriordesign.data.Design;
import com.example.aiinteriordesign.data.DesignRepository;
import com.example.aiinteriordesign.data.LocalImageStore;
import com.example.aiinteriordesign.data.ShareHelper;
import android.net.Uri;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Detailed inspection activity for viewing a specific saved interior design concept.
 * <p>
 * Authored by: <b>Laraib Safdar (BSCS-24F-0213 / BSCS-24F-0193)</b> - Part 4 Presentation Layer.
 * </p>
 * <p>
 * <b>Features & Safety Constraints:</b>
 * <ul>
 *     <li>Loads authoritative fresh record from Firestore via {@code DesignRepository.getDesign()}.</li>
 *     <li>Renders generated and original photos with graceful missing-file fallback handling (OI-26).</li>
 *     <li>Debounces rapid favorite toggling to prevent race conditions.</li>
 *     <li>Executes two-phase atomic deletion: confirms with user -> deletes Firestore document -> cleans up local image file.</li>
 *     <li><b>Safety Invariant:</b> Never deletes the user's original uploaded camera/gallery photo.</li>
 * </ul>
 * </p>
 */
public class DesignDetailActivity extends AppCompatActivity {

    public static final String EXTRA_DESIGN_ID = "extra_design_id";
    public static final String EXTRA_DESIGN = "extra_design";

    private ImageView ivGeneratedDetail;
    private TextView tvGeneratedDetailFallback;
    private ImageView ivOriginalDetail;
    private TextView tvOriginalDetailFallback;
    private ImageButton btnFavoriteDetail;
    private ImageButton btnDeleteDetail;
    private ImageButton btnDownloadDetail;
    private ImageButton btnShareDetail;

    private TextView tvDetailTitle;
    private TextView tvDetailDate;
    private TextView chipRoomType;
    private TextView chipStyle;
    private TextView chipColors;
    private TextView tvDetailPrompt;
    private ProgressBar progressBarDetail;

    private DesignRepository repository;
    private Design currentDesign;
    private String designId;
    private boolean isUpdatingFavorite = false;
    private boolean isDeleting = false;
    private boolean isExporting = false;
    private boolean isSharing = false;

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_design_detail);

        repository = new DesignRepository();

        initViews();
        setupToolbar();

        // Extract Intent extras
        designId = getIntent().getStringExtra(EXTRA_DESIGN_ID);
        if (getIntent().hasExtra(EXTRA_DESIGN)) {
            currentDesign = (Design) getIntent().getSerializableExtra(EXTRA_DESIGN);
            if (designId == null && currentDesign != null) {
                designId = currentDesign.getId();
            }
            if (currentDesign != null) {
                bindDesignData(currentDesign);
            }
        }

        if (designId == null || designId.trim().isEmpty()) {
            Toast.makeText(this, "Error: Invalid design reference.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        fetchDesignDetails();
    }

    private void initViews() {
        ivGeneratedDetail = findViewById(R.id.ivGeneratedDetail);
        tvGeneratedDetailFallback = findViewById(R.id.tvGeneratedDetailFallback);
        ivOriginalDetail = findViewById(R.id.ivOriginalDetail);
        tvOriginalDetailFallback = findViewById(R.id.tvOriginalDetailFallback);
        btnFavoriteDetail = findViewById(R.id.btnFavoriteDetail);
        btnDeleteDetail = findViewById(R.id.btnDeleteDetail);
        btnDownloadDetail = findViewById(R.id.btnDownloadDetail);
        btnShareDetail = findViewById(R.id.btnShareDetail);

        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailDate = findViewById(R.id.tvDetailDate);
        chipRoomType = findViewById(R.id.chipRoomType);
        chipStyle = findViewById(R.id.chipStyle);
        chipColors = findViewById(R.id.chipColors);
        tvDetailPrompt = findViewById(R.id.tvDetailPrompt);
        progressBarDetail = findViewById(R.id.progressBarDetail);

        btnFavoriteDetail.setOnClickListener(v -> handleFavoriteToggle());
        btnDeleteDetail.setOnClickListener(v -> confirmAndDeleteDesign());
        btnDownloadDetail.setOnClickListener(v -> handleDownload());
        btnShareDetail.setOnClickListener(v -> handleShare());
    }

    private void setupToolbar() {
        View toolbar = findViewById(R.id.toolbarDetail);
        if (toolbar != null) {
            toolbar.setOnClickListener(v -> finish());
        }
    }

    private void fetchDesignDetails() {
        progressBarDetail.setVisibility(View.VISIBLE);

        repository.getDesign(designId, new DesignRepository.RepositoryCallback<Design>() {
            @Override
            public void onSuccess(Design design) {
                if (isFinishing() || isDestroyed()) return;
                progressBarDetail.setVisibility(View.GONE);
                currentDesign = design;
                bindDesignData(design);
            }

            @Override
            public void onError(Exception exception) {
                if (isFinishing() || isDestroyed()) return;
                progressBarDetail.setVisibility(View.GONE);
                if (currentDesign == null) {
                    Toast.makeText(DesignDetailActivity.this, "Failed to load design details: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void bindDesignData(Design design) {
        if (design == null) return;

        tvDetailTitle.setText(design.getTitle());
        tvDetailDate.setText("Created on " + dateFormat.format(new Date(design.getCreatedAt())));
        chipRoomType.setText(design.getRoomType());
        chipStyle.setText(design.getStyle());
        chipColors.setText(design.getColors() != null && !design.getColors().isEmpty() ? design.getColors() : "Default");
        tvDetailPrompt.setText(design.getPrompt());

        // Favorite Button Icon
        updateFavoriteButtonIcon(design.isFavorite());

        // Load Generated Image
        String genPath = design.getGeneratedImagePath();
        if (LocalImageStore.isImageStored(this, genPath) && genPath != null) {
            tvGeneratedDetailFallback.setVisibility(View.GONE);
            Glide.with(this)
                    .load(new File(genPath))
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.error_image)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(ivGeneratedDetail);
        } else {
            Glide.with(this).clear(ivGeneratedDetail);
            ivGeneratedDetail.setImageResource(R.drawable.placeholder_image);
            tvGeneratedDetailFallback.setVisibility(View.VISIBLE);
            tvGeneratedDetailFallback.setText(R.string.image_unavailable_fallback);
        }

        // Load Original Source Photo
        String origPath = design.getOriginalImagePath();
        if (origPath != null && new File(origPath).exists()) {
            tvOriginalDetailFallback.setVisibility(View.GONE);
            Glide.with(this)
                    .load(new File(origPath))
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.error_image)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(ivOriginalDetail);
        } else {
            Glide.with(this).clear(ivOriginalDetail);
            ivOriginalDetail.setImageResource(R.drawable.placeholder_image);
            tvOriginalDetailFallback.setVisibility(View.VISIBLE);
            tvOriginalDetailFallback.setText(R.string.image_unavailable_fallback);
        }
    }

    private void updateFavoriteButtonIcon(boolean isFavorite) {
        if (isFavorite) {
            btnFavoriteDetail.setImageResource(R.drawable.ic_favorite_filled);
            btnFavoriteDetail.setContentDescription("Bookmarked as favorite");
        } else {
            btnFavoriteDetail.setImageResource(R.drawable.ic_favorite_border);
            btnFavoriteDetail.setContentDescription("Not bookmarked");
        }
    }

    private void handleFavoriteToggle() {
        if (isUpdatingFavorite || currentDesign == null) return;
        isUpdatingFavorite = true;
        btnFavoriteDetail.setEnabled(false);

        boolean newFavoriteState = !currentDesign.isFavorite();

        repository.updateFavorite(designId, newFavoriteState, new DesignRepository.RepositoryCallback<Void>() {
            @Override
            public void onSuccess(Void result) {
                if (isFinishing() || isDestroyed()) return;
                isUpdatingFavorite = false;
                btnFavoriteDetail.setEnabled(true);
                currentDesign.setFavorite(newFavoriteState);
                updateFavoriteButtonIcon(newFavoriteState);
                setResult(RESULT_OK);
            }

            @Override
            public void onError(Exception exception) {
                if (isFinishing() || isDestroyed()) return;
                isUpdatingFavorite = false;
                btnFavoriteDetail.setEnabled(true);
                Toast.makeText(DesignDetailActivity.this, R.string.favorite_update_failed, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void confirmAndDeleteDesign() {
        if (isDeleting || currentDesign == null) return;

        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_confirm_title)
                .setMessage(R.string.delete_confirm_message)
                .setPositiveButton(R.string.action_delete, (dialog, which) -> executeTwoPhaseDeletion())
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    private void executeTwoPhaseDeletion() {
        isDeleting = true;
        progressBarDetail.setVisibility(View.VISIBLE);
        btnDeleteDetail.setEnabled(false);

        // Step 1: Retain generated image path before deleting database record
        final String generatedPath = currentDesign.getGeneratedImagePath();

        // Step 2: Delete Firestore document
        repository.deleteDesign(designId, new DesignRepository.RepositoryCallback<Void>() {
            @Override
            public void onSuccess(Void result) {
                if (isFinishing() || isDestroyed()) return;

                // Step 3: Delete local generated image file (never delete original uploaded room photo)
                boolean fileDeleted = LocalImageStore.deleteStoredImage(DesignDetailActivity.this, generatedPath);

                if (fileDeleted) {
                    Toast.makeText(DesignDetailActivity.this, R.string.delete_success, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(DesignDetailActivity.this, R.string.delete_partial_failure, Toast.LENGTH_LONG).show();
                }

                setResult(RESULT_OK);
                finish();
            }

            @Override
            public void onError(Exception exception) {
                if (isFinishing() || isDestroyed()) return;
                isDeleting = false;
                progressBarDetail.setVisibility(View.GONE);
                btnDeleteDetail.setEnabled(true);
                Toast.makeText(DesignDetailActivity.this, "Failed to delete: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleDownload() {
        if (isExporting || currentDesign == null) return;

        final String generatedPath = currentDesign.getGeneratedImagePath();
        if (!LocalImageStore.isImageStored(this, generatedPath)) {
            Toast.makeText(this, R.string.image_not_available_download, Toast.LENGTH_SHORT).show();
            return;
        }

        isExporting = true;
        btnDownloadDetail.setEnabled(false);
        progressBarDetail.setVisibility(View.VISIBLE);

        final String title = currentDesign.getTitle();
        LocalImageStore.exportToGallery(this, generatedPath, title, new LocalImageStore.StorageCallback<Uri>() {
            @Override
            public void onSuccess(Uri result) {
                if (isFinishing() || isDestroyed()) return;
                isExporting = false;
                btnDownloadDetail.setEnabled(true);
                progressBarDetail.setVisibility(View.GONE);
                Toast.makeText(DesignDetailActivity.this, R.string.download_success, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(Exception exception) {
                if (isFinishing() || isDestroyed()) return;
                isExporting = false;
                btnDownloadDetail.setEnabled(true);
                progressBarDetail.setVisibility(View.GONE);
                Toast.makeText(DesignDetailActivity.this, R.string.download_failed, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleShare() {
        if (isSharing || currentDesign == null) return;

        final String generatedPath = currentDesign.getGeneratedImagePath();
        if (!LocalImageStore.isImageStored(this, generatedPath)) {
            Toast.makeText(this, R.string.image_not_available_share, Toast.LENGTH_SHORT).show();
            return;
        }

        isSharing = true;
        btnShareDetail.setEnabled(false);

        ShareHelper.shareDesignImage(this, generatedPath, currentDesign.getTitle(), new ShareHelper.ShareCallback() {
            @Override
            public void onSuccess() {
                if (isFinishing() || isDestroyed()) return;
                isSharing = false;
                btnShareDetail.setEnabled(true);
            }

            @Override
            public void onError(Exception exception) {
                if (isFinishing() || isDestroyed()) return;
                isSharing = false;
                btnShareDetail.setEnabled(true);
                Toast.makeText(DesignDetailActivity.this, "Failed to share: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
