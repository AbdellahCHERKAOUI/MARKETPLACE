package com.example.marketplace.services.cartItem;

import com.example.marketplace.dto.cartItem.CartItemDtoRequest;
import com.example.marketplace.dto.cartItem.CartItemDtoResponse;

import java.util.List;

public interface CartItemService {
    CartItemDtoResponse createCartItem(CartItemDtoRequest cartItemDtoRequest);
    CartItemDtoResponse updateCartItem(Long id, CartItemDtoRequest cartItemDtoRequest);
    void deleteCartItem(Long id);
    CartItemDtoResponse getCartItemById(Long id);
    List<CartItemDtoResponse> getAllCartItems();
}
