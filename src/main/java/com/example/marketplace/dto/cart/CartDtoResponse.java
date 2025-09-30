package com.example.marketplace.dto.cart;

import com.example.marketplace.dto.cartItem.CartItemDtoResponse;
import com.example.marketplace.dto.user.UserDtoResponse;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
public class CartDtoResponse {
    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UserDtoResponse customer; // full customer details
    private List<CartItemDtoResponse> items;
}
