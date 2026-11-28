package com.example.aiinteriordesign.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.aiinteriordesign.R;
import com.example.aiinteriordesign.data.Design;
import com.example.aiinteriordesign.data.LocalImageStore;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Reusable RecyclerView Adapter for displaying design cards in History and Favorites screens.
 * <p>
 * Authored by: <b>Laraib Safdar (BSCS-24F-0213 / BSCS-24F-0193)</b> - Part 4 Presentation Layer.
 * </p>
 * <p>
 * <b>Features:</b>
 * <ul>
 *     <li>Glide image caching with placeholder and error drawables.</li>
 *     <li>Graceful fallback ("Image unavailable on this device") when local file is missing (OI-26).</li>
 *     <li>Recycled view request cancellation to prevent image glitches and memory leaks.</li>
 *     <li>Item click and favorite toggle callback dispatching.</li>
 * </ul>
 * </p>
 */
public class DesignAdapter extends RecyclerView.Adapter<DesignAdapter.DesignViewHolder> {

    public interface OnDesignClickListener {
        void onDesignClick(Design design);
        void onFavoriteToggle(Design design, int position);
    }

    private final Context context;
    private final List<Design> designList = new ArrayList<>();
    private final OnDesignClickListener listener;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    public DesignAdapter(Context context, OnDesignClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setDesigns(List<Design> newDesigns) {
        this.designList.clear();
        if (newDesigns != null) {
            this.designList.addAll(newDesigns);
        }
        notifyDataSetChanged();
    }

    public void removeDesignAt(int position) {
        if (position >= 0 && position < designList.size()) {
            designList.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void updateDesignAt(int position, Design updatedDesign) {
        if (position >= 0 && position < designList.size() && updatedDesign != null) {
            designList.set(position, updatedDesign);
            notifyItemChanged(position);
        }
    }

    public List<Design> getDesigns() {
        return new ArrayList<>(designList);
    }

    @Override
    public DesignViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_design_card, parent, false);
        return new DesignViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DesignViewHolder holder, int position) {
        Design design = designList.get(position);

        holder.tvTitle.setText(design.getTitle());
        holder.tvRoomType.setText(design.getRoomType());
        holder.tvStyle.setText(design.getStyle());
        holder.tvCreatedAt.setText(dateFormat.format(new Date(design.getCreatedAt())));

        // Favorite Button State
        if (design.isFavorite()) {
            holder.btnFavorite.setImageResource(R.drawable.ic_favorite_filled);
            holder.btnFavorite.setContentDescription("Bookmarked as favorite");
        } else {
            holder.btnFavorite.setImageResource(R.drawable.ic_favorite_border);
            holder.btnFavorite.setContentDescription("Not bookmarked");
        }

        // Image Availability Check (Local Storage Baseline / OI-26)
        String generatedPath = design.getGeneratedImagePath();
        boolean isAvailable = LocalImageStore.isImageStored(context, generatedPath);

        if (isAvailable && generatedPath != null) {
            holder.tvImageFallback.setVisibility(View.GONE);
            Glide.with(context)
                    .load(new File(generatedPath))
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.error_image)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(holder.ivDesignImage);
        } else {
            // Local file missing (e.g. accessed on secondary device or data cleared)
            Glide.with(context).clear(holder.ivDesignImage);
            holder.ivDesignImage.setImageResource(R.drawable.placeholder_image);
            holder.tvImageFallback.setVisibility(View.VISIBLE);
            holder.tvImageFallback.setText(R.string.image_unavailable_fallback);
        }

        // Click Handlers
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDesignClick(design);
            }
        });

        holder.btnFavorite.setOnClickListener(v -> {
            if (listener != null) {
                listener.onFavoriteToggle(design, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public void onViewRecycled(DesignViewHolder holder) {
        super.onViewRecycled(holder);
        // Cancel pending image requests to prevent memory leaks and image swapping on reuse
        Glide.with(context).clear(holder.ivDesignImage);
    }

    @Override
    public int getItemCount() {
        return designList.size();
    }

    public static class DesignViewHolder extends RecyclerView.ViewHolder {
        public final ImageView ivDesignImage;
        public final TextView tvImageFallback;
        public final ImageButton btnFavorite;
        public final TextView tvTitle;
        public final TextView tvRoomType;
        public final TextView tvStyle;
        public final TextView tvCreatedAt;

        public DesignViewHolder(View itemView) {
            super(itemView);
            ivDesignImage = itemView.findViewById(R.id.ivDesignImage);
            tvImageFallback = itemView.findViewById(R.id.tvImageFallback);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvRoomType = itemView.findViewById(R.id.tvRoomType);
            tvStyle = itemView.findViewById(R.id.tvStyle);
            tvCreatedAt = itemView.findViewById(R.id.tvCreatedAt);
        }
    }
}
