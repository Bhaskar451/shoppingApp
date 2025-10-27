package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.Review;

/**
 * Repository for Review persistence.
 * Author: Bhaskar
 */
public interface ReviewRepository extends JpaRepository<Review, Long> {
}