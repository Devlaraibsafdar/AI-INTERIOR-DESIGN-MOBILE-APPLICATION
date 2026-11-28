package com.example.aiinteriordesign.history;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.aiinteriordesign.R;
import com.example.aiinteriordesign.data.Design;
import com.example.aiinteriordesign.data.DesignRepository;

import java.util.List;

/**
 * Fragment presenting the chronological history of the authenticated user's saved designs.
 * <p>
 * Authored by: <b>Laraib Safdar (BSCS-24F-0213 / BSCS-24F-0193)</b> - Part 4 Presentation Layer.
 * </p>
 * <p>
 * <b>Requirements & Behavior:</b>
 * <ul>
 *     <li>Queries {@link DesignRepository#getDesigns} ordered newest first by {@code createdAt}.</li>
 *     <li>Supports pull-to-refresh via {@link SwipeRefreshLayout}.</li>
 *     <li>Handles Loading, Empty, and Error states cleanly.</li>
 *     <li>Refreshes automatically in {@code onResume()} when returning from detail inspection.</li>
 *     <li>Dispatches item clicks to {@link DesignDetailActivity}.</li>
 * </ul>
 * </p>
 */
public class HistoryFragment extends Fragment implements DesignAdapter.OnDesignClickListener {

    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefresh;
    private ProgressBar progressBar;
    private LinearLayout layoutEmpty;
    private TextView tvError;

    private DesignAdapter adapter;
    private DesignRepository repository;
    private boolean isLoading = false;

    public HistoryFragment() {
        // Required empty public constructor
    }

    public static HistoryFragment newInstance() {
        return new HistoryFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Context context = getContext();
        repository = new DesignRepository();

        recyclerView = view.findViewById(R.id.recyclerViewHistory);
        swipeRefresh = view.findViewById(R.id.swipeRefreshHistory);
        progressBar = view.findViewById(R.id.progressBarHistory);
        layoutEmpty = view.findViewById(R.id.layoutEmptyHistory);
        tvError = view.findViewById(R.id.tvErrorHistory);

        adapter = new DesignAdapter(context, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(() -> loadDesigns(true));
    }

    @Override
    public void onResume() {
        super.onResume();
        loadDesigns(false);
    }

    /**
     * Loads the authenticated user's saved designs asynchronously from Cloud Firestore.
     *
     * @param isSwipeRefresh True if triggered by pull-to-refresh
     */
    public void loadDesigns(boolean isSwipeRefresh) {
        if (isLoading) return;
        isLoading = true;

        if (!isSwipeRefresh) {
            progressBar.setVisibility(View.VISIBLE);
        }
        layoutEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);

        repository.getDesigns(new DesignRepository.RepositoryCallback<List<Design>>() {
            @Override
            public void onSuccess(List<Design> designs) {
                if (!isAdded()) return;
                isLoading = false;
                progressBar.setVisibility(View.GONE);
                swipeRefresh.setRefreshing(false);

                if (designs == null || designs.isEmpty()) {
                    recyclerView.setVisibility(View.GONE);
                    layoutEmpty.setVisibility(View.VISIBLE);
                    adapter.setDesigns(null);
                } else {
                    layoutEmpty.setVisibility(View.GONE);
                    recyclerView.setVisibility(View.VISIBLE);
                    adapter.setDesigns(designs);
                }
            }

            @Override
            public void onError(Exception exception) {
                if (!isAdded()) return;
                isLoading = false;
                progressBar.setVisibility(View.GONE);
                swipeRefresh.setRefreshing(false);

                tvError.setVisibility(View.VISIBLE);
                tvError.setText("Failed to load history: " + exception.getMessage());
            }
        });
    }

    @Override
    public void onDesignClick(Design design) {
        if (getContext() == null || design == null) return;
        Intent intent = new Intent(getContext(), DesignDetailActivity.class);
        intent.putExtra(DesignDetailActivity.EXTRA_DESIGN_ID, design.getId());
        intent.putExtra(DesignDetailActivity.EXTRA_DESIGN, design);
        startActivity(intent);
    }

    @Override
    public void onFavoriteToggle(Design design, int position) {
        if (getContext() == null || design == null) return;

        boolean newFavoriteState = !design.isFavorite();
        repository.updateFavorite(design.getId(), newFavoriteState, new DesignRepository.RepositoryCallback<Void>() {
            @Override
            public void onSuccess(Void result) {
                if (!isAdded()) return;
                design.setFavorite(newFavoriteState);
                adapter.updateDesignAt(position, design);
            }

            @Override
            public void onError(Exception exception) {
                if (!isAdded()) return;
                Toast.makeText(getContext(), R.string.favorite_update_failed, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
