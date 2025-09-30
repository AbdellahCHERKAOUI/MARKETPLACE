package com.example.marketplace.services.orderItem;

import com.example.marketplace.dto.orderItem.OrderItemDtoRequest;
import com.example.marketplace.dto.orderItem.OrderItemDtoResponse;
import com.example.marketplace.entities.Order;
import com.example.marketplace.entities.OrderItem;
import com.example.marketplace.entities.Product;
import com.example.marketplace.mapper.OrderItemMapper;
import com.example.marketplace.repositories.OrderItemRepository;
import com.example.marketplace.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderItemServiceImpl implements OrderItemService {
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private ProductRepository productRepository;
    public OrderItemServiceImpl(OrderItemMapper orderItemMapper,OrderItemRepository orderItemRepository,
                                ProductRepository productRepository){
        this.orderItemMapper=orderItemMapper;
        this.orderItemRepository=orderItemRepository;
        this.productRepository=productRepository;
    }
    @Override
    public OrderItemDtoResponse createOrderItem(OrderItemDtoRequest orderItemDtoRequest) {
        OrderItem orderItem=orderItemMapper.toEntity(orderItemDtoRequest);
        Product product=productRepository.findById(orderItemDtoRequest.getProductId()).
                orElseThrow(()->new RuntimeException("Product not found"));
        orderItem.setProduct(product);
        OrderItem orderItemSaved=orderItemRepository.save(orderItem);
        return orderItemMapper.toDto(orderItemSaved);
    }

    @Override
    public OrderItemDtoResponse updateOrderItem(Long id, OrderItemDtoRequest orderItemDtoRequest) {
        OrderItem orderItem=orderItemRepository.findById(id).
                orElseThrow(()->new RuntimeException("orderItem not found with id "+ id));
        orderItem.setPrice(orderItemDtoRequest.getPrice());
        orderItem.setQuantity(orderItemDtoRequest.getQuantity());
        Product product=productRepository.findById(orderItemDtoRequest.getProductId())
                        .orElseThrow(()->new RuntimeException("Product not found with id "+orderItemDtoRequest.getProductId()));
        orderItem.setProduct(product);
        OrderItem orderItemSaved=orderItemRepository.save(orderItem);
        return orderItemMapper.toDto(orderItemSaved);
    }

    @Override
    public void deleteOrderItem(Long id) {
    OrderItem orderItem=orderItemRepository.findById(id)
            .orElseThrow(()->new RuntimeException("orderItem not found with id "+id));
    orderItemRepository.delete(orderItem);
    }

    @Override
    public OrderItemDtoResponse getOrderItemById(Long id) {
        OrderItem orderItem=orderItemRepository.findById(id)
                .orElseThrow(()->new RuntimeException("orderItem not found with id "+id));
        return orderItemMapper.toDto(orderItem);
    }

    @Override
    public List<OrderItemDtoResponse> getAllOrderItems() {
        List<OrderItem> items=orderItemRepository.findAll();
        List<OrderItemDtoResponse>itemDtoResponses=orderItemMapper.toDto(items);
        return itemDtoResponses;
    }
}
