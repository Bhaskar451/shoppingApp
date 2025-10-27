package com.yash.ecomshopping.service;

import com.yash.ecomshopping.dto.ReviewDTO;
import com.yash.ecomshopping.model.Review;

import java.util.List;

/**
 * Service for Review management.
 * Author: Bhaskar
 */
public interface ReviewService {
    List<Review> getAll();
    Review getById(Long id);
    Review save(Review review);
    void delete(Long id);
    List<ReviewDTO> getReviewsByProduct(Long productId);
}