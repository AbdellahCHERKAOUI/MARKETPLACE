package com.example.marketplace.dto.cartItem;

import com.example.marketplace.dto.product.ProductDtoResponse;
import lombok.Data;

@Data
public class CartItemDtoResponse {
    private Long id;
    private ProductDtoResponse product; // full product details
    private Integer quantity;
}
