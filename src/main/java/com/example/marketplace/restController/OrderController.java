package com.example.marketplace.restController;

import com.example.marketplace.dto.order.OrderDtoRequest;
import com.example.marketplace.dto.order.OrderDtoResponse;
import com.example.marketplace.entities.Order;
import com.example.marketplace.entities.User;
import com.example.marketplace.services.order.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;
    private OrderController(OrderService orderService){
        this.orderService=orderService;
    }
    @PostMapping("/createOrder")
    public ResponseEntity<OrderDtoResponse> createOrder(@RequestBody OrderDtoRequest orderDtoRequest){
        OrderDtoResponse orderDtoResponse=orderService.createOrder(orderDtoRequest);
    return ResponseEntity.ok(orderDtoResponse);
    }

}
