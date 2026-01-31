package com.bilalcandemir.cinerate.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.network.NetworkCallback;
import com.bilalcandemir.cinerate.repository.MovieRepository;

import java.util.List;

public class HomeViewModel extends ViewModel {

    private MovieRepository movieRepository;
    private MutableLiveData<List<Movie>> popularMovies = new MutableLiveData<>();
    private MutableLiveData<List<Movie>> topRatedMovies = new MutableLiveData<>();
    private MutableLiveData<List<Movie>> latestMovies = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public HomeViewModel() {
        movieRepository = MovieRepository.getInstance();
        loadMovies();
    }

    public LiveData<List<Movie>> getPopularMovies() {
        return popularMovies;
    }

    public LiveData<List<Movie>> getTopRatedMovies() {
        return topRatedMovies;
    }

    public LiveData<List<Movie>> getLatestMovies() {
        return latestMovies;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadMovies() {
        loadPopularMovies();
        loadTopRatedMovies();
        loadLatestMovies();
    }

    private void loadPopularMovies() {
        Log.d("HomeViewModel", "Loading popular movies...");
        movieRepository.getMovies("popular", new NetworkCallback<List<Movie>>() {
            @Override
            public void onSuccess(List<Movie> data) {
                Log.d("HomeViewModel", "Popular movies loaded successfully. Count: " + (data != null ? data.size() : 0));
                popularMovies.postValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                Log.e("HomeViewModel", "Error loading popular movies: " + errorMessage);
                HomeViewModel.this.errorMessage.postValue("Popular movies: " + errorMessage);
            }

            @Override
            public void onLoading(boolean isLoading) {
                Log.d("HomeViewModel", "Popular movies loading: " + isLoading);
                HomeViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }

    private void loadTopRatedMovies() {
        movieRepository.getMovies("top_rated", new NetworkCallback<List<Movie>>() {
            @Override
            public void onSuccess(List<Movie> data) {
                topRatedMovies.postValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                HomeViewModel.this.errorMessage.postValue("Top rated movies: " + errorMessage);
            }

            @Override
            public void onLoading(boolean isLoading) {
                HomeViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }

    private void loadLatestMovies() {
        movieRepository.getMovies("latest", new NetworkCallback<List<Movie>>() {
            @Override
            public void onSuccess(List<Movie> data) {
                latestMovies.postValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                HomeViewModel.this.errorMessage.postValue("Latest movies: " + errorMessage);
            }

            @Override
            public void onLoading(boolean isLoading) {
                HomeViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }
} 