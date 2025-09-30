package com.example.marketplace.dto.cartItem;

import lombok.Data;

@Data
public class CartItemDtoRequest {
    private Long productId; // only the ID of the product
    private Integer quantity;
}
