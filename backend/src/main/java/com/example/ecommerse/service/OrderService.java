package com.example.ecommerse.service;

import com.example.ecommerse.dto.OrderItemRequest;
import com.example.ecommerse.dto.OrderRequest;
import com.example.ecommerse.model.Order;
import com.example.ecommerse.model.OrderItem;
import com.example.ecommerse.model.Product;
import com.example.ecommerse.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final ProductService productService;
    private final OrderRepository orderRepository;

    public OrderService(ProductService productService,
                        OrderRepository orderRepository) {
        this.productService = productService;
        this.orderRepository = orderRepository;
    }

    public Order createOrder(String username, OrderRequest request) {

        BigDecimal total = BigDecimal.ZERO;

        // paste the code block here

    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersForUser(String username) {
        return orderRepository
                .findByCustomerUsernameOrderByCreatedAtDesc(username);
    }
}
