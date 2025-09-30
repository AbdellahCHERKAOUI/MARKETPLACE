package com.example.marketplace.services.payment;

import com.example.marketplace.dto.payment.PaymentDtoRequest;
import com.example.marketplace.dto.payment.PaymentDtoResponse;

import java.util.List;

public interface PaymentService {
    PaymentDtoResponse createPayment(PaymentDtoRequest payment);
    PaymentDtoResponse updatePayment(Long id, PaymentDtoRequest payment);
    void deletePayment(Long id);
    PaymentDtoResponse getPaymentById(Long id);
    List<PaymentDtoResponse> getAllPayments();
}
