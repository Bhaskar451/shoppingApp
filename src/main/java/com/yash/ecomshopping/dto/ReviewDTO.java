package com.yash.ecomshopping.dto;

import java.time.LocalDateTime;

/**
 * DTO for Review.
 * Author: Bhaskar
 */
public class ReviewDTO {

    private Long id;
    private int rating;
    private String title;
    private String comment;
    private LocalDateTime createdAt;
    private Long productId;
    private Long userId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}