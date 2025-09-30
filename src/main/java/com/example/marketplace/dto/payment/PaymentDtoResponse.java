package com.example.marketplace.dto.payment;

import com.example.marketplace.enums.PaymentMethod;
import com.example.marketplace.enums.PaymentStatus;

import java.time.LocalDateTime;

public class PaymentDtoResponse {
    private Long id;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private String transactionId;
    private Double amount;
    private LocalDateTime createdAt;
    private Long orderId;
}
