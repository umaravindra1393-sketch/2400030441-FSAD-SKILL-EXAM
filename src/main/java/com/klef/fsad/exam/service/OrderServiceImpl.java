package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // POST - Add a new order
    @Override
    public String addOrder(Order order) {
        // Validate that Order ID is provided
        if (order.getOrderId() == 0) {
            return "Order ID must be provided manually and cannot be zero/null.";
        }

        // Check if order with the same ID already exists
        if (orderRepository.existsById(order.getOrderId())) {
            return "Order with ID " + order.getOrderId() + " already exists.";
        }

        orderRepository.save(order);
        return "Order added successfully with ID: " + order.getOrderId();
    }

    // GET - Retrieve all orders
    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // GET - Retrieve order by ID
    @Override
    public Order getOrderById(int orderId) {
        Optional<Order> optional = orderRepository.findById(orderId);
        return optional.orElse(null);
    }
}
