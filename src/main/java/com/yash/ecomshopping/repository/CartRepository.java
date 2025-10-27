package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.Cart;

/**
 * Repository for Cart persistence.
 * Author: Bhaskar
 */
public interface CartRepository extends JpaRepository<Cart, Long> {
}