package com.orderflow.service;

import com.orderflow.model.*;
import com.orderflow.repository.CustomerRepository;
import com.orderflow.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

	private final OrderRepository orderRepository;
	private final CustomerRepository customerRepository;

	public OrderService(
			OrderRepository orderRepository,
			CustomerRepository customerRepository) {

		this.orderRepository = orderRepository;
		this.customerRepository = customerRepository;
	}

	@Transactional
	public OrderResponse createOrder(CreateOrderRequest request) {

		Customer customer = customerRepository.findById(
				request.getCustomerId()
		).orElseThrow(() ->
				new IllegalArgumentException("Customer not found")
		);

		Order order = new Order(
				customer,
				request.getAmount(),
				"PLACED"
		);

		Order savedOrder = orderRepository.save(order);

		return new OrderResponse(
				savedOrder.getOrderId(),
				savedOrder.getCustomer().getName(),
				savedOrder.getAmount(),
				savedOrder.getStatus()
		);
	}

	@Transactional(readOnly = true)
	public List<OrderResponse> getAllOrders() {

		return orderRepository.findAllWithCustomer()
				.stream()
				.map(order -> new OrderResponse(
						order.getOrderId(),
						order.getCustomer().getName(),
						order.getAmount(),
						order.getStatus()
				))
				.toList();
	}
}