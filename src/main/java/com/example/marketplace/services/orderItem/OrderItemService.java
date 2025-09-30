package com.example.marketplace.services.orderItem;

import com.example.marketplace.dto.orderItem.OrderItemDtoRequest;
import com.example.marketplace.dto.orderItem.OrderItemDtoResponse;

import java.util.List;

public interface OrderItemService {
    OrderItemDtoResponse createOrderItem(OrderItemDtoRequest orderItemDtoRequest);
    OrderItemDtoResponse updateOrderItem(Long id, OrderItemDtoRequest orderItemDtoRequest);
    void deleteOrderItem(Long id);
    OrderItemDtoResponse getOrderItemById(Long id);
    List<OrderItemDtoResponse> getAllOrderItems();
}
