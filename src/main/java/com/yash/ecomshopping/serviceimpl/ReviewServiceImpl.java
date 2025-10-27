package com.yash.ecomshopping.serviceimpl;

import com.yash.ecomshopping.dto.ReviewDTO;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.model.Review;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.repository.ProductRepository;
import com.yash.ecomshopping.repository.ReviewRepository;
import com.yash.ecomshopping.repository.UserRepository;
import com.yash.ecomshopping.service.ReviewService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of ReviewService.
 * Author: Bhaskar
 */
@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    @Override
    public Review getById(Long id) {
        return reviewRepository.findById(id).orElse(null);
    }

    @Override
    public Review save(Review review) {
        if (review.getProduct() != null && review.getProduct().getId() != null) {
            Product p = productRepository.findById(review.getProduct().getId()).orElse(null);
            review.setProduct(p);
        }
        if (review.getUser() != null && review.getUser().getId() != null) {
            User u = userRepository.findById(review.getUser().getId()).orElse(null);
            review.setUser(u);
        }
        review.setCreatedAt(LocalDateTime.now());
        return reviewRepository.save(review);
    }

    @Override
    public void delete(Long id) {
        reviewRepository.deleteById(id);
    }

    @Override
    public List<ReviewDTO> getReviewsByProduct(Long productId) {
        return reviewRepository.findAll().stream()
                .filter(r -> r.getProduct() != null && r.getProduct().getId().equals(productId))
                .map(r -> {
                    ReviewDTO dto = new ReviewDTO();
                    dto.setId(r.getId());
                    dto.setRating(r.getRating());
                    dto.setTitle(r.getTitle());
                    dto.setComment(r.getComment());
                    dto.setCreatedAt(r.getCreatedAt());
                    dto.setProductId(r.getProduct() != null ? r.getProduct().getId() : null);
                    dto.setUserId(r.getUser() != null ? r.getUser().getId() : null);
                    return dto;
                }).collect(Collectors.toList());
    }
}