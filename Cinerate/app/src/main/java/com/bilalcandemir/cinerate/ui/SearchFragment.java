package com.bilalcandemir.cinerate.ui;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bilalcandemir.cinerate.R;
import com.bilalcandemir.cinerate.adapter.MovieSearchAdapter;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.viewmodel.SearchViewModel;

import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    private SearchViewModel viewModel;
    
    private EditText etSearch;
    private ImageView ivSearchIcon;
    private RecyclerView rvSearchResults;
    private TextView tvNoResults;
    private TextView tvSearchHint;
    
    private MovieSearchAdapter searchAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_search, container, false);
        
        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);
        
        initViews(root);
        setupRecyclerView();
        setupObservers();
        setupSearchListener();
        
        return root;
    }
    
    private void initViews(View root) {
        etSearch = root.findViewById(R.id.et_search);
        ivSearchIcon = root.findViewById(R.id.iv_search_icon);
        rvSearchResults = root.findViewById(R.id.rv_search_results);
        tvNoResults = root.findViewById(R.id.tv_no_results);
        tvSearchHint = root.findViewById(R.id.tv_search_hint);
    }
    
    private void setupRecyclerView() {
        searchAdapter = new MovieSearchAdapter(new ArrayList<>(), this::onMovieClick);
        rvSearchResults.setLayoutManager(new LinearLayoutManager(getContext()));
        rvSearchResults.setAdapter(searchAdapter);
    }
    
    private void setupObservers() {
        // Observe search results
        viewModel.getSearchResults().observe(getViewLifecycleOwner(), movies -> {
            if (movies != null) {
                if (movies.isEmpty()) {
                    showNoResults();
                } else {
                    showSearchResults(movies);
                }
            } else {
                showSearchHint();
            }
        });
        
        // Observe loading state
        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            // TODO: Show/hide loading indicator
        });
        
        // Observe error messages
        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void setupSearchListener() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                if (query.length() >= 2) {
                    viewModel.searchMovies(query);
                } else if (query.isEmpty()) {
                    viewModel.clearSearch();
                }
            }
        });
    }
    
    private void showSearchResults(List<Movie> movies) {
        rvSearchResults.setVisibility(View.VISIBLE);
        tvNoResults.setVisibility(View.GONE);
        tvSearchHint.setVisibility(View.GONE);
        searchAdapter.updateMovies(movies);
    }
    
    private void showNoResults() {
        rvSearchResults.setVisibility(View.GONE);
        tvNoResults.setVisibility(View.VISIBLE);
        tvSearchHint.setVisibility(View.GONE);
    }
    
    private void showSearchHint() {
        rvSearchResults.setVisibility(View.GONE);
        tvNoResults.setVisibility(View.GONE);
        tvSearchHint.setVisibility(View.VISIBLE);
    }
    
    private void onMovieClick(Movie movie) {
        // Navigate to movie detail
        Bundle bundle = new Bundle();
        bundle.putLong("movieId", movie.getId());
        Navigation.findNavController(requireView()).navigate(R.id.action_search_to_movie_detail, bundle);
    }
}