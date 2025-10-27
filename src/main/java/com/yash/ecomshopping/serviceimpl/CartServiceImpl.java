package com.yash.ecomshopping.serviceimpl;

import com.yash.ecomshopping.dto.CartDTO;
import com.yash.ecomshopping.dto.CartItemDTO;
import com.yash.ecomshopping.model.Cart;
import com.yash.ecomshopping.model.CartItem;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.repository.CartItemRepository;
import com.yash.ecomshopping.repository.CartRepository;
import com.yash.ecomshopping.repository.ProductRepository;
import com.yash.ecomshopping.repository.UserRepository;
import com.yash.ecomshopping.service.CartService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of CartService.
 * Author: Bhaskar
 */
@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Cart> getAll() {
        return cartRepository.findAll();
    }

    @Override
    public Cart getById(Long id) {
        return cartRepository.findById(id).orElse(null);
    }

    @Override
    public Cart save(Cart cart) {
        if (cart.getUser() != null && cart.getUser().getId() != null) {
            User u = userRepository.findById(cart.getUser().getId()).orElse(null);
            cart.setUser(u);
        }
        if (cart.getItems() != null) {
            cart.getItems().forEach(item -> {
                if (item.getProduct() != null && item.getProduct().getId() != null) {
                    item.setProduct(productRepository.findById(item.getProduct().getId()).orElse(null));
                }
            });
        }
        return cartRepository.save(cart);
    }

    @Override
    public void delete(Long id) {
        cartRepository.deleteById(id);
    }

    @Override
    public CartDTO getCartDTO(Long cartId) {
        Cart cart = getById(cartId);
        if (cart == null) return null;
        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUser() != null ? cart.getUser().getId() : null);
        if (cart.getItems() != null) {
            List<CartItemDTO> items = cart.getItems().stream().map(item -> {
                CartItemDTO it = new CartItemDTO();
                it.setId(item.getId());
                it.setProductId(item.getProduct() != null ? item.getProduct().getId() : null);
                it.setQuantity(item.getQuantity());
                it.setUnitPrice(item.getUnitPrice());
                return it;
            }).collect(Collectors.toList());
            dto.setItems(items);
            BigDecimal total = items.stream()
                    .map(i -> i.getUnitPrice() != null ? i.getUnitPrice().multiply(new BigDecimal(i.getQuantity())) : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            dto.setTotalAmount(total);
        }
        return dto;
    }
}