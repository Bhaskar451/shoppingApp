package com.yash.ecomshopping.service;

import com.yash.ecomshopping.model.OrderItem;

import java.util.List;

/**
 * Service for managing order items.
 * Author: Bhaskar
 */
public interface OrderItemService {
    List<OrderItem> getAll();
    OrderItem getById(Long id);
    OrderItem save(OrderItem item);
    void delete(Long id);
}