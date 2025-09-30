/*
package com.example.marketplace.mapper;

import com.example.marketplace.dto.cart.CartDtoRequest;
import com.example.marketplace.dto.cart.CartDtoResponse;
import com.example.marketplace.entities.Cart;
import com.example.marketplace.entities.User;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

public class CartMapper{
    public static Cart toEntity(CartDtoRequest cartDtoRequest, User customer){
        Cart cart=new Cart();
        cart.setCustomer(customer);
        cart.setCreatedAt(LocalDateTime.now());;
        cart.setUpdatedAt(LocalDateTime.now());
        cart.setItems(cartDtoRequest.getItems() != null ?
                cartDtoRequest.getItems().stream()
                        .map(itemDto -> CartItemMapper.toEntity(itemDto, cart))
                        .collect(Collectors.toList())
                : null
        );
        return cart;
    }

    public static CartDtoResponse toDto(Cart cart){
        CartDtoResponse dtoResponse=new CartDtoResponse();
        dtoResponse.setId(cart.getId());
        dtoResponse.setCreatedAt(cart.getCreatedAt());
        dtoResponse.setUpdatedAt(cart.getUpdatedAt());
        if (cart.getItems() != null) {
            dtoResponse.setItemIds(
                    cart.getItems().stream()
                            .map(CartItem::getId)
                            .collect(Collectors.toList())
            );
        }
        return dtoResponse;
    }

}
*/
