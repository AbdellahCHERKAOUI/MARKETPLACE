package com.example.marketplace.services.cart;

import com.example.marketplace.dto.cart.CartDtoRequest;
import com.example.marketplace.dto.cart.CartDtoResponse;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CartServiceImpl implements CartService {

    @Override
    public CartDtoResponse createCart(CartDtoRequest cartDtoRequest) {
        return null;
    }

    @Override
    public CartDtoResponse updateCart(Long id, CartDtoRequest cartDtoRequest) {
        return null;
    }

    @Override
    public void deleteCart(Long id) {

    }

    @Override
    public CartDtoResponse getCartById(Long id) {
        return null;
    }

    @Override
    public List<CartDtoResponse> getAllCarts() {
        return null;
    }
}
