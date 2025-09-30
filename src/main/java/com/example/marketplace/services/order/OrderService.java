package com.example.marketplace.services.order;

import com.example.marketplace.dto.order.OrderDtoRequest;
import com.example.marketplace.dto.order.OrderDtoResponse;
import com.example.marketplace.entities.User;

import java.util.List;

public interface OrderService {
    OrderDtoResponse createOrder(OrderDtoRequest orderDtoRequest);
    OrderDtoResponse updateOrder(Long id, OrderDtoRequest orderDtoRequest);
    void deleteOrder(Long id);
    OrderDtoResponse getOrderById(Long id);
    List<OrderDtoResponse> getAllOrders();
}
