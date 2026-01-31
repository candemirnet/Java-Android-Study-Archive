package com.example.atil_retrofit_kripto_para.model;

import com.google.gson.annotations.SerializedName;

public class Quote {

    @SerializedName("USD")
    private Usd usd;

    public Usd getUsd(){
        return usd;
    }
}
