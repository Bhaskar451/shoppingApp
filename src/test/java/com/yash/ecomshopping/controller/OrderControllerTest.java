package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.OrderDTO;
import com.yash.ecomshopping.dto.OrderItemDTO;
import com.yash.ecomshopping.model.Order;
import com.yash.ecomshopping.model.User;
import com.yash.ecomshopping.service.OrderService;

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
 * Unit tests for {@link OrderController}.
 * Verifies CRUD endpoints and user-specific order retrieval.
 * Author: Bhaskar
 */
class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllOrders() {
        Order o = new Order();
        o.setId(1L);
        o.setTotalAmount(BigDecimal.TEN);

        when(orderService.getAll()).thenReturn(Collections.singletonList(o));

        ResponseEntity<List<Order>> response = orderController.getAllOrders();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testGetById_Found() {
        Order o = new Order();
        o.setId(2L);
        o.setStatus("PENDING");

        when(orderService.getById(2L)).thenReturn(o);

        ResponseEntity<Order> response = orderController.getById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("PENDING", response.getBody().getStatus());
    }

    @Test
    void testGetById_NotFound() {
        when(orderService.getById(99L)).thenReturn(null);

        ResponseEntity<Order> response = orderController.getById(99L);

        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testSaveOrder() {
        Order o = new Order();
        o.setId(3L);
        o.setOrderDate(LocalDateTime.now());
        o.setTotalAmount(BigDecimal.valueOf(100));

        when(orderService.save(o)).thenReturn(o);

        ResponseEntity<Order> response = orderController.saveOrder(o);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(3L, response.getBody().getId());
    }

    @Test
    void testDeleteOrder() {
        doNothing().when(orderService).delete(4L);

        ResponseEntity<Void> response = orderController.deleteOrder(4L);

        assertEquals(204, response.getStatusCodeValue());
    }

    @Test
    void testGetOrdersByUser() {
        OrderItemDTO itemDto = new OrderItemDTO();
        itemDto.setId(1L);
        itemDto.setProductId(2L);
        itemDto.setQuantity(1);
        itemDto.setUnitPrice(BigDecimal.valueOf(50));

        OrderDTO dto = new OrderDTO();
        dto.setId(5L);
        dto.setUserId(10L);
        dto.setItems(Collections.singletonList(itemDto));

        when(orderService.getOrdersByUser(10L)).thenReturn(Collections.singletonList(dto));

        ResponseEntity<List<OrderDTO>> response = orderController.getOrdersByUser(10L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        assertEquals(10L, response.getBody().get(0).getUserId());
        verify(orderService, times(1)).getOrdersByUser(10L);
    }
}