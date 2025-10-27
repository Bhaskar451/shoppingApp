package com.yash.ecomshopping.controller;

import com.yash.ecomshopping.dto.PaymentDTO;
import com.yash.ecomshopping.model.Payment;
import com.yash.ecomshopping.service.PaymentService;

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
 * Unit tests for {@link PaymentController}.
 * <p>
 * Verifies CRUD endpoints and DTO retrieval provided by the PaymentController.
 * Uses Mockito to mock PaymentService and validate controller responses.
 * </p>
 * Author: Bhaskar
 */
class PaymentControllerTest {

    /**
     * Mocked PaymentService to isolate controller behavior.
     */
    @Mock
    private PaymentService paymentService;

    /**
     * Controller under test with mocked dependencies injected.
     */
    @InjectMocks
    private PaymentController paymentController;

    /**
     * Initialize Mockito annotations before each test.
     */
    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test GET /api/payments
     * Verifies that controller returns all payments provided by the service.
     */
    @Test
    void testGetAll() {
        Payment p = new Payment();
        p.setId(1L);
        p.setAmount(BigDecimal.valueOf(200));
        p.setStatus("COMPLETED");

        when(paymentService.getAll()).thenReturn(Collections.singletonList(p));

        ResponseEntity<List<Payment>> response = paymentController.getAll();

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("COMPLETED", response.getBody().get(0).getStatus());
        verify(paymentService, times(1)).getAll();
    }

    /**
     * Test GET /api/payments/{id} when payment exists.
     */
    @Test
    void testGetById_Found() {
        Payment p = new Payment();
        p.setId(2L);
        p.setStatus("PENDING");

        when(paymentService.getById(2L)).thenReturn(p);

        ResponseEntity<Payment> response = paymentController.getById(2L);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("PENDING", response.getBody().getStatus());
        verify(paymentService, times(1)).getById(2L);
    }

    /**
     * Test GET /api/payments/{id} when payment does not exist.
     */
    @Test
    void testGetById_NotFound() {
        when(paymentService.getById(99L)).thenReturn(null);

        ResponseEntity<Payment> response = paymentController.getById(99L);

        assertEquals(404, response.getStatusCodeValue());
        verify(paymentService, times(1)).getById(99L);
    }

    /**
     * Test POST /api/payments
     * Verifies saving (create/update) of a payment and returned entity.
     */
    @Test
    void testSave() {
        Payment p = new Payment();
        p.setId(3L);
        p.setAmount(BigDecimal.valueOf(300));

        when(paymentService.save(p)).thenReturn(p);

        ResponseEntity<Payment> response = paymentController.save(p);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(3L, response.getBody().getId());
        verify(paymentService, times(1)).save(p);
    }

    /**
     * Test DELETE /api/payments/{id}
     * Verifies deletion returns HTTP 204 No Content.
     */
    @Test
    void testDelete() {
        doNothing().when(paymentService).delete(4L);

        ResponseEntity<Void> response = paymentController.delete(4L);

        assertEquals(204, response.getStatusCodeValue());
        verify(paymentService, times(1)).delete(4L);
    }

    /**
     * Test GET /api/payments/dto/{id}
     * Verifies the custom endpoint that returns a PaymentDTO for a given id.
     */
    @Test
    void testGetPaymentDTO() {
        PaymentDTO dto = new PaymentDTO();
        dto.setId(5L);
        dto.setProvider("STRIPE");
        dto.setAmount(BigDecimal.valueOf(150));
        dto.setStatus("COMPLETED");
        dto.setPaidAt(LocalDateTime.now());

        when(paymentService.getPaymentDTO(5L)).thenReturn(dto);

        ResponseEntity<PaymentDTO> response = paymentController.getPaymentDTO(5L);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("STRIPE", response.getBody().getProvider());
        verify(paymentService, times(1)).getPaymentDTO(5L);
    }
}