package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.CartItem;

/**
 * Repository for CartItem persistence.
 * Author: Bhaskar
 */
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}