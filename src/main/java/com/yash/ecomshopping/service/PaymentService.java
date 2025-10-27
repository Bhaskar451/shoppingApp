package com.yash.ecomshopping.service;

import com.yash.ecomshopping.dto.PaymentDTO;
import com.yash.ecomshopping.model.Payment;

import java.util.List;

/**
 * Service for payments.
 * Author: Bhaskar
 */
public interface PaymentService {
    List<Payment> getAll();
    Payment getById(Long id);
    Payment save(Payment payment);
    void delete(Long id);
    PaymentDTO getPaymentDTO(Long id);
}