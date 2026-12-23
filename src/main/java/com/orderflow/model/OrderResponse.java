package com.orderflow.model;

public class OrderResponse {

    private Long orderId;
    private String customerName;
    private double amount;
    private String status;

    public OrderResponse(
            Long orderId,
            String customerName,
            double amount,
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

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}