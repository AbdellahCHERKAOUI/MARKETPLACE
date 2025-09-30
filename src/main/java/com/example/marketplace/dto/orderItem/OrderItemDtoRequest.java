package com.example.marketplace.dto.orderItem;
import lombok.Data;

@Data
public class OrderItemDtoRequest {
    private Integer quantity;
    private Double price;
    private Long productId;
}
