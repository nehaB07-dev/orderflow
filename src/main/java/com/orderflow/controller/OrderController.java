package com.orderflow.controller;

import com.orderflow.model.CreateOrderRequest;
import com.orderflow.model.Order;
import com.orderflow.model.OrderResponse;
import com.orderflow.service.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getOrders() {

        return List.of(
                new Order(101L, "Neha", 2500),
                new Order(102L, "Rahul", 4500),
                new Order(103L, "Priya", 3000)
        );
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        OrderResponse response   = orderService.createOrder(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}