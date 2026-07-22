package com.example.ecommerse.repository;

import com.example.ecommerse.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByCustomerUsernameOrderByCreatedAtDesc(
            String customerUsername
    );
}
