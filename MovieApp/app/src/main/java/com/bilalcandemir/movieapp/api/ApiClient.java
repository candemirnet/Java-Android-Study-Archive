package com.bilalcandemir.movieapp.api;

import com.bilalcandemir.movieapp.config.ApiConfig;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String BASE_URL = ApiConfig.BASE_URL;
    private static ApiClient instance;
    private ApiService apiService;

    private ApiClient(){
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);


    }

    public static synchronized ApiClient getInstance(){

        if(instance == null) {
            instance = new ApiClient();
        }
        return instance;

    }

    public ApiService getApiService(){
        return apiService;
    }
}
