package com.bilalcandemir.movieapp.model;

import java.math.BigDecimal;

public class MovieDetail {
    private Long id;
    private String title;
    private String description;
    private String releaseDate;
    private Integer duration;
    private BigDecimal rating;
    private String posterUrl;
    private String categoryName;
    private String directorName;
    private String directorBirthDate;
    private String directorBiography;

    public MovieDetail() {
    }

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDirectorName() {
        return directorName;
    }

    public void setDirectorName(String directorName) {
        this.directorName = directorName;
    }

    public String getDirectorBirthDate() {
        return directorBirthDate;
    }

    public void setDirectorBirthDate(String directorBirthDate) {
        this.directorBirthDate = directorBirthDate;
    }

    public String getDirectorBiography() {
        return directorBiography;
    }

    public void setDirectorBiography(String directorBiography) {
        this.directorBiography = directorBiography;
    }

    @Override
    public String toString() {
        return "MovieDetail{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", duration=" + duration +
                ", rating=" + rating +
                ", categoryName='" + categoryName + '\'' +
                ", directorName='" + directorName + '\'' +
                '}';
    }
}
