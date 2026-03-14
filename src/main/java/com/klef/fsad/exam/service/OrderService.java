package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Order;

import java.util.List;

public interface OrderService {

    // POST - Add a new order
    String addOrder(Order order);

    // GET - Retrieve all orders
    List<Order> getAllOrders();

    // GET - Retrieve a single order by ID
    Order getOrderById(int orderId);
}
