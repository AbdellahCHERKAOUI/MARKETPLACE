package com.example.marketplace.services.cart;

import com.example.marketplace.dto.cart.CartDtoRequest;
import com.example.marketplace.dto.cart.CartDtoResponse;

import java.util.List;

public interface CartService {
    CartDtoResponse createCart(CartDtoRequest cartDtoRequest);
    CartDtoResponse updateCart(Long id, CartDtoRequest cartDtoRequest);
    void deleteCart(Long id);
    CartDtoResponse getCartById(Long id);
    List<CartDtoResponse> getAllCarts();
}
