package com.yash.ecomshopping.service;

import com.yash.ecomshopping.dto.OrderDTO;
import com.yash.ecomshopping.model.Order;

import java.util.List;

/**
 * Service for managing orders.
 * Author: Bhaskar
 */
public interface OrderService {
    List<Order> getAll();
    Order getById(Long id);
    Order save(Order order);
    void delete(Long id);
    List<OrderDTO> getOrdersByUser(Long userId);
}