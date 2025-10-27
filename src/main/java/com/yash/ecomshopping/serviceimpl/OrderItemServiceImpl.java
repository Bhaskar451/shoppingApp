package com.yash.ecomshopping.serviceimpl;

import com.yash.ecomshopping.model.OrderItem;
import com.yash.ecomshopping.repository.OrderItemRepository;
import com.yash.ecomshopping.repository.OrderRepository;
import com.yash.ecomshopping.repository.ProductRepository;
import com.yash.ecomshopping.service.OrderItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementation of OrderItemService.
 * Author: Bhaskar
 */
@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public java.util.List<OrderItem> getAll() {
        return orderItemRepository.findAll();
    }

    @Override
    public OrderItem getById(Long id) {
        return orderItemRepository.findById(id).orElse(null);
    }

    @Override
    public OrderItem save(OrderItem item) {
        if (item.getOrder() != null && item.getOrder().getId() != null) {
            item.setOrder(orderRepository.findById(item.getOrder().getId()).orElse(null));
        }
        if (item.getProduct() != null && item.getProduct().getId() != null) {
            item.setProduct(productRepository.findById(item.getProduct().getId()).orElse(null));
        }
        return orderItemRepository.save(item);
    }

    @Override
    public void delete(Long id) {
        orderItemRepository.deleteById(id);
    }
}