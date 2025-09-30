package com.example.marketplace.mapper;

import com.example.marketplace.dto.order.OrderDtoRequest;
import com.example.marketplace.dto.order.OrderDtoResponse;
import com.example.marketplace.dto.orderItem.OrderItemDtoResponse;
import com.example.marketplace.entities.Order;
import com.example.marketplace.entities.OrderItem;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {
    // Convert DTO → Entity (without resolving customer)
    public Order toEntity(OrderDtoRequest dto) {
        Order order = new Order();
        order.setStatus(dto.getOrderStatus());
        order.setTotalAmount(dto.getTotalAmount());
        // customer will be set in the service
        return order;
    }

    // Convert Entity → DTO
    public OrderDtoResponse toDto(Order order) {
        OrderDtoResponse dto = new OrderDtoResponse();
        dto.setId(order.getId());
        dto.setOrderStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());

        if (order.getCustomer() != null) {
            dto.setCustomerId(order.getCustomer().getId());
        }

        dto.setPaymentStatus(null); // for later
        dto.setPaymentMethod(null); // for later
        return dto;
    }
    private static OrderItemDtoResponse mapOrderItemToDto(OrderItem item) {
        OrderItemDtoResponse dto = new OrderItemDtoResponse();
        dto.setId(item.getId());
        dto.setProductId(item.getProduct().getId());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        return dto;
    }

}
