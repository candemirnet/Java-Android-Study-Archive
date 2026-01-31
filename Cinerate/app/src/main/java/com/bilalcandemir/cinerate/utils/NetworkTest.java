package com.bilalcandemir.cinerate.utils;

import android.util.Log;

import com.bilalcandemir.cinerate.api.ApiResponse;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.model.User;
import com.bilalcandemir.cinerate.network.ApiService;
import com.bilalcandemir.cinerate.network.NetworkClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NetworkTest {
    
    private static final String TAG = "NetworkTest";
    
    public static void testApiConnection() {
        ApiService apiService = NetworkClient.getInstance().getApiService();
        
        Log.d(TAG, "Testing API connection...");
        
        // Test users endpoint
        Call<List<User>> usersCall = apiService.getUsers();
        usersCall.enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                Log.d(TAG, "Users endpoint test - Success: " + response.isSuccessful() + ", Code: " + response.code());
                if (response.isSuccessful()) {
                    Log.d(TAG, "Users endpoint working correctly. Users count: " + (response.body() != null ? response.body().size() : 0));
                } else {
                    Log.e(TAG, "Users endpoint failed - Code: " + response.code() + ", Message: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                Log.e(TAG, "Users endpoint test failed: " + t.getMessage(), t);
            }
        });
        
        // Test movies endpoint
        Call<List<Movie>> moviesCall = apiService.getMovies("popular");
        moviesCall.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {
                Log.d(TAG, "Movies endpoint test - Success: " + response.isSuccessful() + ", Code: " + response.code());
                if (response.isSuccessful()) {
                    Log.d(TAG, "Movies endpoint working correctly. Movies count: " + (response.body() != null ? response.body().size() : 0));
                } else {
                    Log.e(TAG, "Movies endpoint failed - Code: " + response.code() + ", Message: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                Log.e(TAG, "Movies endpoint test failed: " + t.getMessage(), t);
            }
        });
    }
} 