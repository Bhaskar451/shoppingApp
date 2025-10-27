package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.Order;

/**
 * Repository for Order persistence.
 * Author: Bhaskar
 */
public interface OrderRepository extends JpaRepository<Order, Long> {
}