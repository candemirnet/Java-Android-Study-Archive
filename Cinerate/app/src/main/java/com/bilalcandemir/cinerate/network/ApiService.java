package com.bilalcandemir.cinerate.network;

import com.bilalcandemir.cinerate.api.ApiResponse;
import com.bilalcandemir.cinerate.api.CommentRequest;
import com.bilalcandemir.cinerate.api.RatingRequest;
import com.bilalcandemir.cinerate.model.Comment;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.model.Rating;
import com.bilalcandemir.cinerate.model.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    // User endpoints
    @GET("api/users")
    Call<List<User>> getUsers();

    @GET("api/users/{id}")
    Call<User> getUser(@Path("id") Long userId);

    @GET("api/movies")
    Call<List<Movie>> getMovies(@Query("sort") String sortType);

    @POST("api/movies/{movieId}/ratings")
    Call<Void> rateMovie(
            @Path("movieId") Long movieId,
            @Body RatingRequest request
    );

    @GET("api/movies/search")
    Call<List<Movie>> searchMovies(@Query("query") String query);

    @GET("api/movies/{id}")
    Call<Movie> getMovie(@Path("id") Long id);

    // Rating Endpoints
    @GET("api/movies/{movieId}/ratings")
    Call<List<Rating>> getMovieRatings(@Path("movieId") Long movieId);

    // Comment Endpoints

    @POST("api/movies/{movieId}/comments")
    Call<Void> addComment(@Path("movieId") Long movieId, @Body CommentRequest request);

    @GET("api/movies/{movieId}/comments")
    Call<List<Comment>> getMovieComments(@Path("movieId") Long movieId);
}
