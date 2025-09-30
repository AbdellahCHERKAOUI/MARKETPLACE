package com.example.marketplace.mapper;

import com.example.marketplace.dto.orderItem.OrderItemDtoRequest;
import com.example.marketplace.dto.orderItem.OrderItemDtoResponse;
import com.example.marketplace.dto.product.ProductDtoResponse;
import com.example.marketplace.entities.Order;
import com.example.marketplace.entities.OrderItem;
import com.example.marketplace.entities.Product;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderItemMapper {
    public  OrderItem toEntity(OrderItemDtoRequest dto) {
        OrderItem orderItem = new OrderItem();
        orderItem.setQuantity(dto.getQuantity());
        orderItem.setPrice(dto.getPrice());
        return orderItem;
    }

    public  OrderItemDtoResponse toDto(OrderItem orderItem) {
        OrderItemDtoResponse dto = new OrderItemDtoResponse();
        dto.setId(orderItem.getId()); // OrderItem ID
        dto.setProductId(orderItem.getProduct().getId()); // Product ID
        dto.setQuantity(orderItem.getQuantity());
        dto.setPrice(orderItem.getPrice());
        return dto;
    }
    public List<OrderItemDtoResponse> toDto(List<OrderItem> items) {
        return items.stream()
                .map(this::toDto)
                .toList();
    }
}
