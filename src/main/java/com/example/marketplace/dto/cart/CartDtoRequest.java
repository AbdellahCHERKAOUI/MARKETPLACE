package com.example.marketplace.dto.cart;

import com.example.marketplace.dto.cartItem.CartItemDtoRequest;
import lombok.Data;

import java.util.List;
@Data
public class CartDtoRequest {
    private Long customerId;
    private List<CartItemDtoRequest> items;

}
