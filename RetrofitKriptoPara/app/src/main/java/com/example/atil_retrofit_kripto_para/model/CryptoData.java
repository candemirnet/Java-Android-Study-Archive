package com.example.atil_retrofit_kripto_para.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CryptoData {


    @SerializedName("id")
    private int id;
    @SerializedName("name")

    private String name;
    @SerializedName("symbol")

    private String symbol;
    @SerializedName("slug")

    private String slug;
    @SerializedName("num_market_pairs")

    private int num_market_pairs;
    @SerializedName("date_added")

    private String date_added;
    @SerializedName("tags")

    private List<String> tags;
    @SerializedName("max_supply")


    private double max_supply;
    @SerializedName("circulating_supply")

    private double circulating_supply;
    @SerializedName("total_supply")

    private double total_supply;
    @SerializedName("infinite_supply")

    private boolean infinite_supply;
    @SerializedName("cmc_rank")

    private int cmc_rank;
    @SerializedName("last_updated")

    private String last_updated;
    @SerializedName("quote")

    private Quote quote;


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getSlug() {
        return slug;
    }

    public int getNum_market_pairs() {
        return num_market_pairs;
    }

    public String getDate_added() {
        return date_added;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMax_supply() {
        return max_supply;
    }

    public double getCirculating_supply() {
        return circulating_supply;
    }

    public double getTotal_supply() {
        return total_supply;
    }

    public boolean isInfinite_supply() {
        return infinite_supply;
    }

    public int getCmc_rank() {
        return cmc_rank;
    }

    public String getLast_updated() {
        return last_updated;
    }

    public Quote getQuote() {
        return quote;
    }
}
