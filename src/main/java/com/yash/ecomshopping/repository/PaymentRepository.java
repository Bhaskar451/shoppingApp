package com.yash.ecomshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.ecomshopping.model.Payment;

/**
 * Repository for Payment persistence.
 * Author: Bhaskar
 */
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}