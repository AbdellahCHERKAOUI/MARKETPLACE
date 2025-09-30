package com.example.marketplace.mapper;

import com.example.marketplace.dto.cartItem.CartItemDtoRequest;
import com.example.marketplace.dto.cartItem.CartItemDtoResponse;
import com.example.marketplace.entities.CartItem;

public class CartItemMapper {
    public static CartItem toEntity(CartItemDtoRequest dto) {
        CartItem item = new CartItem();
        item.setQuantity(dto.getQuantity());
        return item;
    }

    public static CartItemDtoResponse toDto(CartItem item) {
        CartItemDtoResponse dto = new CartItemDtoResponse();
        dto.setId(item.getId());
        dto.setQuantity(item.getQuantity());
        return dto;
    }
}
