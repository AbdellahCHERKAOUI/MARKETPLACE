package com.example.marketplace.dto.order;

import com.example.marketplace.dto.orderItem.OrderItemDtoResponse;
import com.example.marketplace.enums.PaymentMethod;
import com.example.marketplace.enums.OrderStatus;
import com.example.marketplace.enums.PaymentStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
public class OrderDtoResponse {
    private Long id;
    private OrderStatus orderStatus;
    private Double totalAmount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long customerId; // full details
    private List<OrderItemDtoResponse> orderItems;
    private PaymentStatus paymentStatus; // enum
    private PaymentMethod paymentMethod;
}
