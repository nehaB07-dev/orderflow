package com.orderflow.repository;

import java.math.BigDecimal;
import java.util.List;

import com.orderflow.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerName(String customerName);

    List<Order> findByStatus(String status);

    List<Order> findByAmountGreaterThan(
            BigDecimal amount);

    List<Order> findByCustomerNameAndStatus(
            String customerName,
            String status);

    @Query("""
       SELECT o
       FROM Order o
       JOIN FETCH o.customer
       """)
    List<Order> findAllWithCustomer();
}