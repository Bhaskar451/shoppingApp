package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.model.OrderItem;
import com.yash.ecomshopping.model.Product;
import com.yash.ecomshopping.service.OrderItemService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link OrderItemController}.
 * Verifies CRUD endpoints for order items.
 * Author: Bhaskar
 */
class OrderItemControllerTest {

    @Mock
    private OrderItemService orderItemService;

    @InjectMocks
    private OrderItemController orderItemController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {
        OrderItem it = new OrderItem();
        it.setId(1L);
        it.setQuantity(2);
        it.setUnitPrice(BigDecimal.valueOf(20));
        it.setProduct(new Product());

        when(orderItemService.getAll()).thenReturn(Collections.singletonList(it));

        ResponseEntity<List<OrderItem>> response = orderItemController.getAll();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testGetById_Found() {
        OrderItem it = new OrderItem();
        it.setId(2L);
        it.setQuantity(1);

        when(orderItemService.getById(2L)).thenReturn(it);

        ResponseEntity<OrderItem> response = orderItemController.getById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getQuantity());
    }

    @Test
    void testGetById_NotFound() {
        when(orderItemService.getById(99L)).thenReturn(null);

        ResponseEntity<OrderItem> response = orderItemController.getById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSave() {
        OrderItem it = new OrderItem();
        it.setId(3L);
        it.setQuantity(5);

        when(orderItemService.save(it)).thenReturn(it);

        ResponseEntity<OrderItem> response = orderItemController.save(it);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(5, response.getBody().getQuantity());
    }

    @Test
    void testDelete() {
        doNothing().when(orderItemService).delete(4L);

        ResponseEntity<Void> response = orderItemController.delete(4L);

        assertEquals(204, response.getStatusCodeValue());
    }
}