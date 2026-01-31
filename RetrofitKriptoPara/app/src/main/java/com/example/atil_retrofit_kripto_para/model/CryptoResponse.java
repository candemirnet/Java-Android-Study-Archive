package com.example.atil_retrofit_kripto_para.model;


import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CryptoResponse {

    @SerializedName("status")
    private Status status;
    @SerializedName("data")
    private List<CryptoData> data;


    public Status getStatus() {
        return status;
    }

    public List<CryptoData> getData() {
        return data;
    }


}




