package com.example.marketplace.dto.orderItem;

import lombok.Data;

import java.util.List;

@Data
public class OrderItemDtoResponse {
    private Long id;
    private Integer quantity;
    private Double price;
    private Long productId;

    public OrderItemDtoResponse() {
    }

    public OrderItemDtoResponse(Long id, Integer quantity, Double price,Long productId) {
        this.id = id;
        this.quantity = quantity;
        this.price = price;
        this.productId = productId;
    }
}
