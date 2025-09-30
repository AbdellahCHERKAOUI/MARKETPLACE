package com.example.marketplace.dto.order;
import com.example.marketplace.dto.orderItem.OrderItemDtoRequest;
import com.example.marketplace.enums.OrderStatus;
import com.example.marketplace.enums.PaymentStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
public class OrderDtoRequest {
    private OrderStatus orderStatus;
    private Double totalAmount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long customerId; // only ID to avoid exposing entity
    private List<OrderItemDtoRequest> orderItems; // list of DTOs
    private PaymentStatus paymentStatus;
}
