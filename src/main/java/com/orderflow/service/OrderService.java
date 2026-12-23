package com.orderflow.service;

import com.orderflow.model.CreateOrderRequest;
import com.orderflow.model.OrderResponse;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public OrderResponse createOrder(CreateOrderRequest request) {

        // Temporary ID until we connect PostgreSQL
        Long orderId = 1001L;

        return new OrderResponse(
                orderId,
                request.getCustomerName(),
                request.getAmount(),
                "PLACED"
        );
    }
}