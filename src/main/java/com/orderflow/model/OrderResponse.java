package com.orderflow.model;

import java.math.BigDecimal;

public class OrderResponse {

    private Long orderId;
    private String customerName;
    private BigDecimal amount;
    private String status;

    public OrderResponse(
            Long orderId,
            String customerName,
            BigDecimal amount,
            String status) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}