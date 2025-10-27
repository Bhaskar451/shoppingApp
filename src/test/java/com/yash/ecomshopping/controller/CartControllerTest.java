package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.CartDTO;
import com.yash.ecomshopping.dto.CartItemDTO;
import com.yash.ecomshopping.model.Cart;
import com.yash.ecomshopping.model.CartItem;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.service.CartService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link CartController}.
 * Verifies cart endpoints and cart summary DTO.
 * Author: Bhaskar
 */
class CartControllerTest {

    @Mock
    private CartService cartService;

    @InjectMocks
    private CartController cartController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {
        Cart c = new Cart();
        c.setId(1L);
        c.setCreatedAt(LocalDateTime.now());
        c.setUser(new User());

        when(cartService.getAll()).thenReturn(Collections.singletonList(c));

        ResponseEntity<List<Cart>> response = cartController.getAll();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testGetById_Found() {
        Cart c = new Cart();
        c.setId(2L);

        when(cartService.getById(2L)).thenReturn(c);

        ResponseEntity<Cart> response = cartController.getById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(2L, response.getBody().getId());
    }

    @Test
    void testGetById_NotFound() {
        when(cartService.getById(99L)).thenReturn(null);

        ResponseEntity<Cart> response = cartController.getById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSave() {
        Cart c = new Cart();
        c.setId(3L);

        when(cartService.save(c)).thenReturn(c);

        ResponseEntity<Cart> response = cartController.save(c);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(3L, response.getBody().getId());
    }

    @Test
    void testDelete() {
        doNothing().when(cartService).delete(4L);

        ResponseEntity<Void> response = cartController.delete(4L);

        assertEquals(204, response.getStatusCodeValue());
    }

    @Test
    void testGetCartSummary() {
        CartItemDTO it = new CartItemDTO();
        it.setId(1L);
        it.setProductId(2L);
        it.setQuantity(2);
        it.setUnitPrice(BigDecimal.valueOf(50));

        CartDTO dto = new CartDTO();
        dto.setId(5L);
        dto.setUserId(10L);
        dto.setItems(Collections.singletonList(it));
        dto.setTotalAmount(BigDecimal.valueOf(100));

        when(cartService.getCartDTO(5L)).thenReturn(dto);

        ResponseEntity<CartDTO> response = cartController.getCartSummary(5L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(5L, response.getBody().getId());
        assertEquals(BigDecimal.valueOf(100), response.getBody().getTotalAmount());
        verify(cartService, times(1)).getCartDTO(5L);
    }
}