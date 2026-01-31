package com.bilalcandemir.travelmate.api;

import com.bilalcandemir.travelmate.entites.Place;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("/api/places/list")
    Call<List<Place>> getAllPlaces();
}
