package com.yash.ecomshopping.serviceimpl;

import com.yash.ecomshopping.dto.OrderDTO;
import com.yash.ecomshopping.dto.OrderItemDTO;
import com.yash.ecomshopping.model.Order;
import com.yash.ecomshopping.model.OrderItem;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.repository.OrderRepository;
import com.yash.ecomshopping.repository.UserRepository;
import com.yash.ecomshopping.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of OrderService.
 * Author: Bhaskar
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    @Override
    public Order getById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public Order save(Order order) {
        if (order.getUser() != null && order.getUser().getId() != null) {
            User u = userRepository.findById(order.getUser().getId()).orElse(null);
            order.setUser(u);
        }
        if (order.getItems() != null) {
            order.getItems().forEach(item -> item.setOrder(order));
        }
        return orderRepository.save(order);
    }

    @Override
    public void delete(Long id) {
        orderRepository.deleteById(id);
    }

    @Override
    public List<OrderDTO> getOrdersByUser(Long userId) {
        return orderRepository.findAll().stream()
                .filter(o -> o.getUser() != null && o.getUser().getId().equals(userId))
                .map(o -> {
                    OrderDTO dto = new OrderDTO();
                    dto.setId(o.getId());
                    dto.setOrderDate(o.getOrderDate());
                    dto.setTotalAmount(o.getTotalAmount());
                    dto.setStatus(o.getStatus());
                    dto.setUserId(o.getUser() != null ? o.getUser().getId() : null);
                    if (o.getItems() != null) {
                        List<OrderItemDTO> items = o.getItems().stream().map(item -> {
                            OrderItemDTO it = new OrderItemDTO();
                            it.setId(item.getId());
                            it.setProductId(item.getProduct() != null ? item.getProduct().getId() : null);
                            it.setQuantity(item.getQuantity());
                            it.setUnitPrice(item.getUnitPrice());
                            return it;
                        }).collect(Collectors.toList());
                        dto.setItems(items);
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }
}