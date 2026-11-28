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
 * Fragment presenting only bookmarked favorite designs for the authenticated user.
 * <p>
 * Authored by: <b>Laraib Safdar (BSCS-24F-0213 / BSCS-24F-0193)</b> - Part 4 Presentation Layer.
 * </p>
 * <p>
 * <b>Requirements & Behavior:</b>
 * <ul>
 *     <li>Queries {@link DesignRepository#getFavorites} (where {@code isFavorite == true}).</li>
 *     <li>Reuses {@link DesignAdapter}.</li>
 *     <li>Removes un-favorited designs from the list in real-time.</li>
 *     <li>Displays empty state when no bookmarked favorites exist.</li>
 *     <li>Refreshes automatically in {@code onResume()} for seamless synchronization.</li>
 * </ul>
 * </p>
 */
public class FavoritesFragment extends Fragment implements DesignAdapter.OnDesignClickListener {

    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefresh;
    private ProgressBar progressBar;
    private LinearLayout layoutEmpty;
    private TextView tvError;

    private DesignAdapter adapter;
    private DesignRepository repository;
    private boolean isLoading = false;

    public FavoritesFragment() {
        // Required empty public constructor
    }

    public static FavoritesFragment newInstance() {
        return new FavoritesFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Context context = getContext();
        repository = new DesignRepository();

        recyclerView = view.findViewById(R.id.recyclerViewFavorites);
        swipeRefresh = view.findViewById(R.id.swipeRefreshFavorites);
        progressBar = view.findViewById(R.id.progressBarFavorites);
        layoutEmpty = view.findViewById(R.id.layoutEmptyFavorites);
        tvError = view.findViewById(R.id.tvErrorFavorites);

        adapter = new DesignAdapter(context, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(() -> loadFavorites(true));
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFavorites(false);
    }

    /**
     * Loads the authenticated user's favorite designs from Cloud Firestore.
     *
     * @param isSwipeRefresh True if triggered by pull-to-refresh
     */
    public void loadFavorites(boolean isSwipeRefresh) {
        if (isLoading) return;
        isLoading = true;

        if (!isSwipeRefresh) {
            progressBar.setVisibility(View.VISIBLE);
        }
        layoutEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);

        repository.getFavorites(new DesignRepository.RepositoryCallback<List<Design>>() {
            @Override
            public void onSuccess(List<Design> favorites) {
                if (!isAdded()) return;
                isLoading = false;
                progressBar.setVisibility(View.GONE);
                swipeRefresh.setRefreshing(false);

                if (favorites == null || favorites.isEmpty()) {
                    recyclerView.setVisibility(View.GONE);
                    layoutEmpty.setVisibility(View.VISIBLE);
                    adapter.setDesigns(null);
                } else {
                    layoutEmpty.setVisibility(View.GONE);
                    recyclerView.setVisibility(View.VISIBLE);
                    adapter.setDesigns(favorites);
                }
            }

            @Override
            public void onError(Exception exception) {
                if (!isAdded()) return;
                isLoading = false;
                progressBar.setVisibility(View.GONE);
                swipeRefresh.setRefreshing(false);

                tvError.setVisibility(View.VISIBLE);
                tvError.setText("Failed to load favorites: " + exception.getMessage());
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

        // In Favorites screen, toggling always sets favorite to false
        repository.updateFavorite(design.getId(), false, new DesignRepository.RepositoryCallback<Void>() {
            @Override
            public void onSuccess(Void result) {
                if (!isAdded()) return;
                adapter.removeDesignAt(position);
                if (adapter.getItemCount() == 0) {
                    recyclerView.setVisibility(View.GONE);
                    layoutEmpty.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onError(Exception exception) {
                if (!isAdded()) return;
                Toast.makeText(getContext(), R.string.favorite_update_failed, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
