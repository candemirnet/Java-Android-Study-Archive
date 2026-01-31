package com.bilalcandemir.cinerate.repository;

import android.util.Log;

import com.bilalcandemir.cinerate.api.ApiResponse;
import com.bilalcandemir.cinerate.api.CommentRequest;
import com.bilalcandemir.cinerate.api.RatingRequest;
import com.bilalcandemir.cinerate.model.Comment;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.network.ApiService;
import com.bilalcandemir.cinerate.network.NetworkCallback;
import com.bilalcandemir.cinerate.network.NetworkClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {

    private static MovieRepository instance;
    private ApiService apiService;

    private MovieRepository(){
        apiService = NetworkClient.getInstance().getApiService();
    }

    public static synchronized MovieRepository getInstance(){

        if(instance == null){
            instance = new MovieRepository();
        }

        return instance;
    }

    public void getMovies(String sortType, NetworkCallback<List<Movie>> callback){

        callback.onLoading(true);
        
        Log.d("MovieRepository", "Fetching movies with sort type: " + sortType);

        Call<List<Movie>> call = apiService.getMovies(sortType);

        call.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {
                callback.onLoading(false);
                Log.d("MovieRepository", "Response received. Success: " + response.isSuccessful() + ", Code: " + response.code());
                
                if(response.isSuccessful() && response.body() != null){
                    List<Movie> movies = response.body();
                    Log.d("MovieRepository", "Movies count: " + movies.size());
                    callback.onSuccess(movies);
                }else{
                    Log.e("MovieRepository", "Network error. Code: " + response.code() + ", Message: " + response.message());
                    callback.onError("Network error occurred - Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                callback.onLoading(false);
                Log.e("MovieRepository", "Network failure: " + t.getMessage(), t);
                callback.onError("Connection failed: " + t.getMessage());
            }
        });

    }

    public void searchMovies(String query, NetworkCallback<List<Movie>> callback){
        Log.d("MovieRepository", "Searching movies with query: '" + query + "'");
        callback.onLoading(true);

        Call<List<Movie>> call = apiService.searchMovies(query);
        call.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {
                callback.onLoading(false);
                Log.d("MovieRepository", "Search response - Success: " + response.isSuccessful() + ", Code: " + response.code());
                
                if(response.isSuccessful() && response.body() != null){
                    List<Movie> movies = response.body();
                    Log.d("MovieRepository", "Search found " + movies.size() + " movies");
                    callback.onSuccess(movies);
                }else{
                    Log.e("MovieRepository", "Search failed - Code: " + response.code() + ", Message: " + response.message());
                    callback.onError("Search Failed - Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                callback.onLoading(false);
                Log.e("MovieRepository", "Search network failure: " + t.getMessage(), t);
                callback.onError("Search failed: " + t.getMessage());
            }
        });
    }

    public void getMovieDetails(Long movieId, NetworkCallback<Movie> callback){
        callback.onLoading(true);

        Call<Movie> call = apiService.getMovie(movieId);
        call.enqueue(new Callback<Movie>() {
            @Override
            public void onResponse(Call<Movie> call, Response<Movie> response) {
                callback.onLoading(false);
                if(response.isSuccessful() && response.body() != null){
                    Movie movie = response.body();
                    callback.onSuccess(movie);
                }else{
                    callback.onError("Failed to load movie details");
                }
            }

            @Override
            public void onFailure(Call<Movie> call, Throwable t) {
                callback.onLoading(false);
                callback.onError("Connection failed: " + t.getMessage());
            }
        });
    }

    public void rateMovie(Long movieId, Long userId, int score, NetworkCallback<Void> callback){
        callback.onLoading(true);

        RatingRequest request = new RatingRequest(userId,score);
        Call<Void> call = apiService.rateMovie(movieId, request);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                callback.onLoading(false);

                if(response.isSuccessful()){
                    callback.onSuccess(null);
                }else{
                    callback.onError("Failed to submit rating");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                callback.onLoading(false);
                callback.onError("Rating failed: " + t.getMessage());
            }
        });
    }

    public void addComment(Long movieId,Long userId, String content, NetworkCallback<Void> callback){
        callback.onLoading(true);

        CommentRequest request = new CommentRequest(userId,content);
        Call<Void> call = apiService.addComment(movieId,request);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                callback.onLoading(false);
                if(response.isSuccessful()){
                    callback.onSuccess(null);
                }else{
                    callback.onError("Failed to add comment");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                callback.onLoading(false);
                callback.onError("Comment failed: " + t.getMessage());
            }
        });
    }

    public void getMovieComments(Long movieId, NetworkCallback<List<Comment>> callback){
        callback.onLoading(true);

        Call<List<Comment>> call = apiService.getMovieComments(movieId);
        call.enqueue(new Callback<List<Comment>>() {
            @Override
            public void onResponse(Call<List<Comment>> call, Response<List<Comment>> response) {
                callback.onLoading(false);
                if(response.isSuccessful() && response.body() != null){
                    List<Comment> comments = response.body();
                    callback.onSuccess(comments);
                }else{
                    callback.onError("Failed to load comments");
                }
            }

            @Override
            public void onFailure(Call<List<Comment>> call, Throwable t) {
                callback.onLoading(false);
                callback.onError("Failed to load comments: " + t.getMessage());
            }
        });
    }


}
