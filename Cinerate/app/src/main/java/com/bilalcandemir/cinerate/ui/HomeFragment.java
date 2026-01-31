package com.bilalcandemir.cinerate.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.bilalcandemir.cinerate.adapter.MovieHorizontalAdapter;
import com.bilalcandemir.cinerate.R;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.viewmodel.HomeViewModel;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvPopularMovies;
    private RecyclerView rvTopRatedMovies;
    private RecyclerView rvUpcomingMovies;

    private MovieHorizontalAdapter popularMoviesAdapter;
    private MovieHorizontalAdapter topRatedMoviesAdapter;
    private MovieHorizontalAdapter upcomingMoviesAdapter;
    
    private HomeViewModel homeViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_home, container, false);
        
        // Initialize ViewModel
        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        
        initViews(root);
        setupRecyclerViews();
        setupObservers();
        setupClickListeners(root);
        return root;
    }



    private void initViews(View root) {

        rvPopularMovies = root.findViewById(R.id.rv_popular_movies);
        rvTopRatedMovies = root.findViewById(R.id.rv_top_rated_movies);
        rvUpcomingMovies = root.findViewById(R.id.rv_upcoming_movies);
    }

    private void setupRecyclerViews() {
        // Popüler Filmler RecyclerView
        rvPopularMovies.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        popularMoviesAdapter = new MovieHorizontalAdapter(new ArrayList<>(),this::onMovieClick);
        rvPopularMovies.setAdapter(popularMoviesAdapter);

        // En Yüksek Puanlılar RecyclerView
        rvTopRatedMovies.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        topRatedMoviesAdapter = new MovieHorizontalAdapter(new ArrayList<>(), this::onMovieClick);
        rvTopRatedMovies.setAdapter(topRatedMoviesAdapter);

        // Yakında Gelecekler RecyclerView
        rvUpcomingMovies.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));upcomingMoviesAdapter = new MovieHorizontalAdapter(new ArrayList<>(), this::onMovieClick);
        rvUpcomingMovies.setAdapter(upcomingMoviesAdapter);
    }

    private void setupClickListeners(View view) {
        // Arama ikonuna tıklandığında
        view.findViewById(R.id.iv_search).setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.navigation_search);
        });
    }

    private void setupObservers() {
        // Observe popular movies
        homeViewModel.getPopularMovies().observe(getViewLifecycleOwner(), movies -> {
            Log.d("HomeFragment", "Popular movies observed. Count: " + (movies != null ? movies.size() : 0));
            if (movies != null) {
                popularMoviesAdapter.updateMovies(movies);
            }
        });

        // Observe top rated movies
        homeViewModel.getTopRatedMovies().observe(getViewLifecycleOwner(), movies -> {
            Log.d("HomeFragment", "Top rated movies observed. Count: " + (movies != null ? movies.size() : 0));
            if (movies != null) {
                topRatedMoviesAdapter.updateMovies(movies);
            }
        });

        // Observe latest movies
        homeViewModel.getLatestMovies().observe(getViewLifecycleOwner(), movies -> {
            Log.d("HomeFragment", "Latest movies observed. Count: " + (movies != null ? movies.size() : 0));
            if (movies != null) {
                upcomingMoviesAdapter.updateMovies(movies);
            }
        });

        // Observe loading state
        homeViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            Log.d("HomeFragment", "Loading state: " + isLoading);
            // TODO: Show/hide loading indicator
        });

        // Observe error messages
        homeViewModel.getErrorMessage().observe(getViewLifecycleOwner(), errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                Log.e("HomeFragment", "Error message: " + errorMessage);
                Toast.makeText(getContext(), "Network Error: " + errorMessage, Toast.LENGTH_LONG).show();
            }
        });
    }



    private List<Movie> getDummyMovies() {
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie(1L, "The Dark Knight", "Batman fights crime",
                Date.valueOf("2008-07-18"), null, 9.0));
        movies.add(new Movie(2L, "Inception", "Dream within dream",
                Date.valueOf("2010-07-16"), null, 8.8));
        movies.add(new Movie(3L, "Interstellar", "Space exploration",
                Date.valueOf("2014-11-07"), null, 8.6));
        movies.add(new Movie(4L, "The Matrix", "Reality simulation",
                Date.valueOf("1999-03-31"), null, 8.7));
        movies.add(new Movie(5L, "Pulp Fiction", "Crime stories",
                Date.valueOf("1994-10-14"), null, 8.9));

        return movies;
    }

    private void onMovieClick(Movie movie) {
        // Movie detail sayfasına geçiş
        Bundle bundle = new Bundle();
        bundle.putLong("movieId", movie.getId());
        Navigation.findNavController(requireView()).navigate(R.id.action_home_to_movie_detail, bundle);
    }
}