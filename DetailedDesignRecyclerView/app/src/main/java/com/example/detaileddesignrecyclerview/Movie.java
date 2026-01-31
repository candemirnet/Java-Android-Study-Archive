package com.example.detaileddesignrecyclerview;

import android.widget.ImageView;
import android.widget.TextView;

public class Movie {

    private int img;
    private String filmName, filmPrice;

    public Movie(String filmName, String filmPrice, int img){

        this.filmName = filmName;
        this.filmPrice = filmPrice;
        this.img = img;

    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    public String getFilmPrice() {
        return filmPrice;
    }

    public void setFilmPrice(String filmPrice) {
        this.filmPrice = filmPrice;
    }

    public String getFilmName() {
        return filmName;
    }

    public void setFilmName(String filmName) {
        this.filmName = filmName;
    }
}
