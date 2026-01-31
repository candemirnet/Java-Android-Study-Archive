package com.bilalcandemir.cinerate.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bilalcandemir.cinerate.model.Comment;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.network.NetworkCallback;
import com.bilalcandemir.cinerate.repository.MovieRepository;

import java.util.List;

public class MovieDetailViewModel extends ViewModel {

    private MovieRepository movieRepository;
    private MutableLiveData<Movie> movie = new MutableLiveData<>();
    private MutableLiveData<List<Comment>> comments = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private MutableLiveData<Boolean> ratingSuccess = new MutableLiveData<>();
    private MutableLiveData<Boolean> commentSuccess = new MutableLiveData<>();

    public MovieDetailViewModel() {
        movieRepository = MovieRepository.getInstance();
    }

    public LiveData<Movie> getMovie() {
        return movie;
    }

    public LiveData<List<Comment>> getComments() {
        return comments;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public LiveData<Boolean> getRatingSuccess() {
        return ratingSuccess;
    }

    public LiveData<Boolean> getCommentSuccess() {
        return commentSuccess;
    }

    public void loadMovieDetails(Long movieId) {
        loadMovie(movieId);
        loadComments(movieId);
    }

    private void loadMovie(Long movieId) {
        movieRepository.getMovieDetails(movieId, new NetworkCallback<Movie>() {
            @Override
            public void onSuccess(Movie data) {
                movie.postValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                MovieDetailViewModel.this.errorMessage.postValue("Failed to load movie: " + errorMessage);
            }

            @Override
            public void onLoading(boolean isLoading) {
                MovieDetailViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }

    private void loadComments(Long movieId) {
        movieRepository.getMovieComments(movieId, new NetworkCallback<List<Comment>>() {
            @Override
            public void onSuccess(List<Comment> data) {
                comments.postValue(data);
            }

            @Override
            public void onError(String errorMessage) {
                MovieDetailViewModel.this.errorMessage.postValue("Failed to load comments: " + errorMessage);
            }

            @Override
            public void onLoading(boolean isLoading) {
                MovieDetailViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }

    public void rateMovie(Long movieId, Long userId, int score) {
        movieRepository.rateMovie(movieId, userId, score, new NetworkCallback<Void>() {
            @Override
            public void onSuccess(Void data) {
                ratingSuccess.postValue(true);
                // Reload movie details to get updated rating
                loadMovieDetails(movieId);
            }

            @Override
            public void onError(String errorMessage) {
                MovieDetailViewModel.this.errorMessage.postValue("Failed to rate movie: " + errorMessage);
                ratingSuccess.postValue(false);
            }

            @Override
            public void onLoading(boolean isLoading) {
                MovieDetailViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }

    public void addComment(Long movieId, Long userId, String content) {
        movieRepository.addComment(movieId, userId, content, new NetworkCallback<Void>() {
            @Override
            public void onSuccess(Void data) {
                commentSuccess.postValue(true);
                // Reload comments to show the new comment
                loadComments(movieId);
            }

            @Override
            public void onError(String errorMessage) {
                MovieDetailViewModel.this.errorMessage.postValue("Failed to add comment: " + errorMessage);
                commentSuccess.postValue(false);
            }

            @Override
            public void onLoading(boolean isLoading) {
                MovieDetailViewModel.this.isLoading.postValue(isLoading);
            }
        });
    }
} 