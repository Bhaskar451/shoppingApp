package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.CartDTO;
import com.yash.ecomshopping.model.Cart;
import com.yash.ecomshopping.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Cart operations.
 * Author: Bhaskar
 */
@RestController
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public ResponseEntity<List<Cart>> getAll() {
        return ResponseEntity.ok(cartService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cart> getById(@PathVariable Long id) {
        Cart c = cartService.getById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PostMapping
    public ResponseEntity<Cart> save(@RequestBody Cart cart) {
        return ResponseEntity.ok(cartService.save(cart));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cartService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary/{id}")
    public ResponseEntity<CartDTO> getCartSummary(@PathVariable Long id) {
        CartDTO dto = cartService.getCartDTO(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }
}