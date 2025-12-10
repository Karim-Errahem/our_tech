package com.backendourtech.backendourtech.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backendourtech.backendourtech.Model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
