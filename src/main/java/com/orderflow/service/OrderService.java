package com.orderflow.service;

import com.orderflow.model.CreateOrderRequest;
import com.orderflow.model.Order;
import com.orderflow.model.OrderResponse;
import com.orderflow.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

	public OrderService(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	public OrderResponse createOrder(CreateOrderRequest request) {

		Order order = new Order(
				request.getCustomerName(),
				request.getAmount(),
				"PLACED"
		);

		Order savedOrder = orderRepository.save(order);

		return new OrderResponse(
				savedOrder.getOrderId(),
				savedOrder.getCustomerName(),
				savedOrder.getAmount(),
				savedOrder.getStatus()
		);
	}

	public List<OrderResponse> getAllOrders() {

		return orderRepository.findAll()
				.stream()
				.map(order -> new OrderResponse(
						order.getOrderId(),
						order.getCustomerName(),
						order.getAmount(),
						order.getStatus()
				))
				.toList();
	}

	public List<OrderResponse> getOrdersByCustomer(
			String customerName) {

		return orderRepository.findByCustomerName(customerName)
				.stream()
				.map(order -> new OrderResponse(
						order.getOrderId(),
						order.getCustomerName(),
						order.getAmount(),
						order.getStatus()
				))
				.toList();
	}

	public List<OrderResponse> getOrdersByStatus(
			String status) {

		return orderRepository.findByStatus(status)
				.stream()
				.map(order -> new OrderResponse(
						order.getOrderId(),
						order.getCustomerName(),
						order.getAmount(),
						order.getStatus()
				))
				.toList();
	}

	public Page<OrderResponse> getAllOrders(Pageable pageable) {

		return orderRepository.findAll(pageable)
				.map(order -> new OrderResponse(
						order.getOrderId(),
						order.getCustomerName(),
						order.getAmount(),
						order.getStatus()
				));
	}
}
