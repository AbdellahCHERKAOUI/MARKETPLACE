package com.example.marketplace.restController;

import com.example.marketplace.dto.orderItem.OrderItemDtoRequest;
import com.example.marketplace.dto.orderItem.OrderItemDtoResponse;
import com.example.marketplace.entities.Order;
import com.example.marketplace.entities.OrderItem;
import com.example.marketplace.services.orderItem.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orderItem")
public class OrderItemController {
    @Autowired
    private OrderItemService orderItemService;
    public OrderItemController(OrderItemService orderItemService){
        this.orderItemService=orderItemService;
    }

    @PostMapping("/createOrderItem")
    public ResponseEntity<OrderItemDtoResponse>createOrder(@RequestBody OrderItemDtoRequest orderItemDtoRequest){
        OrderItemDtoResponse orderItem=orderItemService.createOrderItem(orderItemDtoRequest);
        return ResponseEntity.ok(orderItem);
    }

    @PutMapping("/updateOrderItem/{id}")
    public ResponseEntity<OrderItemDtoResponse> updateOrderItem(@PathVariable Long id,
                                                                @RequestBody OrderItemDtoRequest orderItemDtoRequest){
        OrderItemDtoResponse orderItemDtoResponse=orderItemService.updateOrderItem(id, orderItemDtoRequest);
        return ResponseEntity.ok(orderItemDtoResponse);
    }
    @DeleteMapping("/deleteOrderItem/{id}")
    public String deleteOrderItem(@PathVariable Long id){
        orderItemService.deleteOrderItem(id);
        return "orderItem deleted successfully";
    }
    @GetMapping("/getOrderItemById/{id}")
    public ResponseEntity<OrderItemDtoResponse> getOrderItemById(@PathVariable Long id){
        OrderItemDtoResponse orderItemDtoResponse=orderItemService.getOrderItemById(id);
        return ResponseEntity.ok(orderItemDtoResponse);
    }
    @GetMapping("/getAllOrderItems")
    public ResponseEntity<List<OrderItemDtoResponse>>getAllOrders(){
        List<OrderItemDtoResponse>itemDtoResponses=orderItemService.getAllOrderItems();
        return ResponseEntity.ok(itemDtoResponses);
    }

}
