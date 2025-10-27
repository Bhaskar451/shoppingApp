package com.yash.ecomshopping.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for Payment.
 * Author: Bhaskar
 */
public class PaymentDTO {

    private Long id;
    private String provider;
    private String transactionId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime paidAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}