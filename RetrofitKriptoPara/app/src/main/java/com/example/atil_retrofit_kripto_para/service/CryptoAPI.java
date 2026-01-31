package com.example.atil_retrofit_kripto_para.service;

import com.example.atil_retrofit_kripto_para.model.CryptoData;
import com.example.atil_retrofit_kripto_para.model.CryptoResponse;

import java.util.List;

import io.reactivex.Observable;
import retrofit2.Call;
import retrofit2.http.GET;

public interface CryptoAPI {

    // GET, POST, UPDATE, DELETE

    @GET("YOUR_API")


    Call<CryptoResponse> getData();


}
