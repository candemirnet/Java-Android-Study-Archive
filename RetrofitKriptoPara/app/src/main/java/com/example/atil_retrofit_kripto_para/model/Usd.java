package com.example.atil_retrofit_kripto_para.model;

import com.google.gson.annotations.SerializedName;

public class Usd {

    @SerializedName("price")

    private double price;
    @SerializedName("volume_24h")

    private double volume_24h;
    @SerializedName("volume_change_24h")
    private double volume_change_24h;
    @SerializedName("percent_change_1h")
    private double percent_change_1h;
    @SerializedName("percent_change_24h")
    private double percent_change_24h;
    @SerializedName("percent_change_7d")
    private double percent_change_7d;
    @SerializedName("percent_change_30d")
    private double percent_change_30d;
    @SerializedName("percent_change_60d")
    private double percent_change_60d;
    @SerializedName("percent_change_90d")
    private double percent_change_90d;

    @SerializedName("market_cap")
    private double market_cap;
    @SerializedName("market_cap_dominance")

    private double market_cap_dominance;
    @SerializedName("last_updated")
    private String last_updated;


    public double getPrice() {
        return price;
    }

    public double getVolume_24h() {
        return volume_24h;
    }

    public double getVolume_change_24h() {
        return volume_change_24h;
    }

    public double getPercent_change_1h() {
        return percent_change_1h;
    }

    public double getPercent_change_24h() {
        return percent_change_24h;
    }

    public double getPercent_change_7d() {
        return percent_change_7d;
    }

    public double getPercent_change_30d() {
        return percent_change_30d;
    }

    public double getPercent_change_60d() {
        return percent_change_60d;
    }

    public double getPercent_change_90d() {
        return percent_change_90d;
    }

    public double getMarket_cap() {
        return market_cap;
    }

    public double getMarket_cap_dominance() {
        return market_cap_dominance;
    }

    public String getLast_updated() {
        return last_updated;
    }
}
