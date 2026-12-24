package com.orderflow.controller;

import com.orderflow.model.CreateOrderRequest;
import com.orderflow.model.OrderResponse;
import com.orderflow.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        OrderResponse response = orderService.createOrder(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // @GetMapping("/customer")
    // public List<OrderResponse> getOrdersByCustomer(
    //         @RequestParam String customerName) {

    //     return orderService.getOrdersByCustomer(customerName);
    // }

    // @GetMapping("/status")
    // public List<OrderResponse> getOrdersByStatus(
    //         @RequestParam String status) {

    //     return orderService.getOrdersByStatus(status);
    // }

    // @GetMapping("/paged")
    // public Page<OrderResponse> getOrdersPaged(
    //         @PageableDefault(size = 10, sort = "orderId")
    //         Pageable pageable) {

    //     return orderService.getAllOrders(pageable);
    // }
}