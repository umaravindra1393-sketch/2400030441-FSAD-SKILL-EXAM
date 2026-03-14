package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * POST - Add a new Order
     * URL : POST http://localhost:8080/api/orders/add
     * Body: JSON { "orderId":..., "name":..., "orderDate":..., "status":..., ... }
     */
    @PostMapping("/add")
    public ResponseEntity<String> addOrder(@RequestBody Order order) {
        String result = orderService.addOrder(order);
        if (result.startsWith("Order added")) {
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }

    /**
     * GET - Retrieve all Orders
     * URL : GET http://localhost:8080/api/orders/all
     */
    @GetMapping("/all")
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    /**
     * GET - Retrieve a single Order by ID
     * URL : GET http://localhost:8080/api/orders/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable int id) {
        Order order = orderService.getOrderById(id);
        if (order != null) {
            return new ResponseEntity<>(order, HttpStatus.OK);
        }
        return new ResponseEntity<>("Order not found with ID: " + id, HttpStatus.NOT_FOUND);
    }
}
