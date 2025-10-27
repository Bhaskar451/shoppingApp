package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.model.OrderItem;
import com.yash.ecomshopping.service.OrderItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for OrderItem management.
 * Author: Bhaskar
 */
@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @GetMapping
    public ResponseEntity<List<OrderItem>> getAll() {
        return ResponseEntity.ok(orderItemService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getById(@PathVariable Long id) {
        OrderItem oi = orderItemService.getById(id);
        if (oi == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(oi);
    }

    @PostMapping
    public ResponseEntity<OrderItem> save(@RequestBody OrderItem item) {
        return ResponseEntity.ok(orderItemService.save(item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}