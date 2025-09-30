package com.example.marketplace.services.order;

import com.example.marketplace.dto.order.OrderDtoRequest;
import com.example.marketplace.dto.order.OrderDtoResponse;
import com.example.marketplace.entities.Order;
import com.example.marketplace.entities.User;
import com.example.marketplace.mapper.OrderMapper;
import com.example.marketplace.repositories.*;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private final OrderRepository orderRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final ProductRepository productRepository;
    @Autowired
    private final OrderItemRepository orderItemRepository;
    @Autowired
    private final PaymentRepository paymentRepository;
    @Autowired
    private  final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository,
                            ProductRepository productRepository, OrderItemRepository orderItemRepository,
                            PaymentRepository paymentRepository,OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
        this.paymentRepository = paymentRepository;
        this.orderMapper=orderMapper;
    }

    @Override
    public OrderDtoResponse createOrder(OrderDtoRequest orderDtoRequest) {
        Order order = orderMapper.toEntity(orderDtoRequest);

        User customer = userRepository.findById(orderDtoRequest.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        order.setCustomer(customer);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    @Override
    public OrderDtoResponse updateOrder(Long id, OrderDtoRequest orderDtoRequest) {
        return null;
    }

    @Override
    public void deleteOrder(Long id) {

    }

    @Override
    public OrderDtoResponse getOrderById(Long id) {
        return null;
    }

    @Override
    public List<OrderDtoResponse> getAllOrders() {
        return null;
    }
}
