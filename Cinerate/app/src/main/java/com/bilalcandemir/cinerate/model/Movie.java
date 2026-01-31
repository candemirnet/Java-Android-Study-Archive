package com.bilalcandemir.cinerate.model;

import java.util.Date;

public class Movie {
    private Long id;
    private String title;
    private String summary;
    private Date releaseDate;
    private String posterUrl;
    private Double averageRating;

    // Constructors
    public Movie() {}

    public Movie(Long id, String title, String summary, Date releaseDate, String posterUrl, Double averageRating) {
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.releaseDate = releaseDate;
        this.posterUrl = posterUrl;
        this.averageRating = averageRating;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public Double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(Double averageRating) {
        this.averageRating = averageRating;
    }

    // Helper methods
    public String getFormattedRating() {
        if (averageRating == null) return "0.0";
        return String.format("%.1f", averageRating);
    }

    public int getRatingProgress() {
        if (averageRating == null) return 0;
        return (int) (averageRating * 10); // 0-100 arası progress değeri
    }

    public String getReleaseYear() {
        if (releaseDate == null) return "";
        return String.valueOf(releaseDate.getYear() + 1900);
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", averageRating=" + averageRating +
                '}';
    }


}
