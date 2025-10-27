package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.ReviewDTO;
import com.yash.ecomshopping.model.Review;
import com.yash.ecomshopping.service.ReviewService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Review management.
 * Author: Bhaskar
 */
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping
    public ResponseEntity<List<Review>> getAll() {
        return ResponseEntity.ok(reviewService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Review> getById(@PathVariable Long id) {
        Review r = reviewService.getById(id);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }

    @PostMapping
    public ResponseEntity<Review> save(@RequestBody Review review) {
        return ResponseEntity.ok(reviewService.save(review));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reviewService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-product")
    public ResponseEntity<List<ReviewDTO>> getByProduct(@RequestParam Long productId) {
        return ResponseEntity.ok(reviewService.getReviewsByProduct(productId));
    }
}