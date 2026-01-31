package com.bilalcandemir.cinerate.model;

public class Comment {

    private Long id;
    private Long userId;
    private Long movieId;
    private String content;
    private String createdAt;
    private String username;

    public Comment() {
    }

    public Comment(Long id, Long userId, Long movieId, String content, String createdAt, String username) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.content = content;
        this.createdAt = createdAt;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    // Helper method for displaying relative time
    public String getTimeAgo() {
        // Bu method'u daha sonra implement edebilirsiniz
        // Şimdilik basit bir string return edelim
        return "2 hours ago";
    }
}
