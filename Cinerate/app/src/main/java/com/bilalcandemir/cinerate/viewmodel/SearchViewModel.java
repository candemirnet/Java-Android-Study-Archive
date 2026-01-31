package com.bilalcandemir.cinerate.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.network.NetworkCallback;
import com.bilalcandemir.cinerate.repository.MovieRepository;

import java.util.List;

public class SearchViewModel extends ViewModel {

    private MovieRepository movieRepository;
    private MutableLiveData<List<Movie>> searchResults = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public SearchViewModel() {
        movieRepository = MovieRepository.getInstance();
    }

    public LiveData<List<Movie>> getSearchResults() {
        return searchResults;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void searchMovies(String query) {
        Log.d("SearchViewModel", "Searching for: '" + query + "'");
        
        if (query == null || query.trim().isEmpty()) {
            Log.d("SearchViewModel", "Query is empty, clearing results");
            searchResults.postValue(null);
            return;
        }

        movieRepository.searchMovies(query.trim(), new NetworkCallback<List<Movie>>() {
            @Override
            public void onSuccess(List<Movie> data) {
                Log.d("SearchViewModel", "Search successful. Found " + (data != null ? data.size() : 0) + " movies");
                searchResults.postValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                Log.e("SearchViewModel", "Search failed: " + errorMessage);
                SearchViewModel.this.errorMessage.postValue("Search failed: " + errorMessage);
            }

            @Override
            public void onLoading(boolean isLoading) {
                Log.d("SearchViewModel", "Search loading: " + isLoading);
                SearchViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }

    public void clearSearch() {
        searchResults.postValue(null);
        errorMessage.postValue(null);
    }
} 