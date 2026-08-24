package com.soa.orderservice.controller;

import com.soa.orderservice.model.OrderRequest;
import com.soa.orderservice.model.OrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @PostMapping("/orders")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        OrderResponse response = new OrderResponse(
            1001, request.getUserId(), request.getRestaurantId(), request.getItems(), "ORDER_PLACED"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
