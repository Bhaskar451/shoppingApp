package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.OrderItem;

/**
 * Repository for OrderItem persistence.
 * Author: Bhaskar
 */
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}