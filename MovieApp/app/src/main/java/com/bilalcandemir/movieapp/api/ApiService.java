package com.bilalcandemir.movieapp.api;

import com.bilalcandemir.movieapp.config.ApiConfig;
import com.bilalcandemir.movieapp.model.Category;
import com.bilalcandemir.movieapp.model.Director;
import com.bilalcandemir.movieapp.model.Movie;
import com.bilalcandemir.movieapp.model.MovieDetail;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    @GET(ApiConfig.API_CATEGORIES)
    Call<List<Category>> getCategories();

    @GET(ApiConfig.API_DIRECTORS)
    Call<List<Director>> getDirectors();

    @GET(ApiConfig.API_MOVIES)
    Call<List<Movie>> getMovies();

    @GET("api/movies/category/{categoryId}")
    Call<List<Movie>> getMovieWithCategory(@Path("categoryId") Long categoryId);

    @GET(ApiConfig.API_MOVIES_SEARCH)
    Call<List<Movie>> searchMovies(@Query("title") String title);

    @GET("api/movies/{id}")
    Call<MovieDetail> getMovieDetail(@Path("id") Long id);
}
