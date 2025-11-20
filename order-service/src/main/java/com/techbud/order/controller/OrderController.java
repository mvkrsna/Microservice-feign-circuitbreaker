package com.techbud.order.controller;

import com.techbud.order.models.OrderRequest;
import com.techbud.order.models.OrderResponse;
import com.techbud.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<?> getOrderById(@RequestParam String orderId) {
        OrderResponse response = orderService.getOrderById(orderId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getAllOrdersByCustomerId")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<?> getAllOrdersByCustomerId(@RequestParam String customerId) {
        List<OrderResponse> responses = orderService.getOrdersByCustomerId(customerId);
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest orderRequest) {
        boolean isOrderCreated =  orderService.saveOrderInformation(orderRequest);
        return new ResponseEntity<>(isOrderCreated ? "Order is Created with Order Info: " + orderRequest : "Order Creation failed", HttpStatus.OK);
    }

}
