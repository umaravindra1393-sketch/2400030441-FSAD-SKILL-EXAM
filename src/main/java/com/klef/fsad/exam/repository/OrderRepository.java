package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    // Find orders by status
    List<Order> findByStatus(String status);

    // Find orders by customer name
    List<Order> findByName(String name);
}
