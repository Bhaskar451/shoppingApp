package com.yash.ecomshopping.serviceimpl;

import com.yash.ecomshopping.dto.PaymentDTO;
import com.yash.ecomshopping.model.Payment;
import com.yash.ecomshopping.repository.PaymentRepository;
import com.yash.ecomshopping.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of PaymentService.
 * Author: Bhaskar
 */
@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }

    @Override
    public Payment getById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    @Override
    public Payment save(Payment payment) {
        return paymentRepository.save(payment);
    }

    @Override
    public void delete(Long id) {
        paymentRepository.deleteById(id);
    }

    @Override
    public PaymentDTO getPaymentDTO(Long id) {
        Payment p = getById(id);
        if (p == null) return null;
        PaymentDTO dto = new PaymentDTO();
        dto.setId(p.getId());
        dto.setProvider(p.getProvider());
        dto.setTransactionId(p.getTransactionId());
        dto.setAmount(p.getAmount());
        dto.setStatus(p.getStatus());
        dto.setPaidAt(p.getPaidAt());
        return dto;
    }
}