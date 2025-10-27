package com.yash.ecomshopping.service;

import com.yash.ecomshopping.dto.CartDTO;
import com.yash.ecomshopping.model.Cart;

import java.util.List;

/**
 * Service for Cart operations.
 * Author: Bhaskar
 */
public interface CartService {
    List<Cart> getAll();
    Cart getById(Long id);
    Cart save(Cart cart);
    void delete(Long id);
    CartDTO getCartDTO(Long cartId);
}