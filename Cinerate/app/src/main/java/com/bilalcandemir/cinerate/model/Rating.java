package com.bilalcandemir.cinerate.model;

public class Rating {
    private int id;
    private int userId;
    private int movieId;
    private int score;
    private String createdAt;
    private String username; // Join ile gelecek

    public Rating() {}

    public Rating(int id, int userId, int movieId, int score,
                  String createdAt, String username) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.score = score;
        this.createdAt = createdAt;
        this.username = username;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}


