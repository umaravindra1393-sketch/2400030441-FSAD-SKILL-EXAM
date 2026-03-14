package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
public class Order {

    // Order ID must be provided manually and must NOT be null
    @Id
    @Column(name = "order_id", nullable = false)
    private int orderId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "total_amount")
    private double totalAmount;

    @Column(name = "customer_email", length = 100)
    private String customerEmail;

    // ── Constructors ───────────────────────────────────────────────────────────
    public Order() {}

    public Order(int orderId, String name, LocalDate orderDate,
                 String status, int quantity, double totalAmount, String customerEmail) {
        this.orderId       = orderId;
        this.name          = name;
        this.orderDate     = orderDate;
        this.status        = status;
        this.quantity      = quantity;
        this.totalAmount   = totalAmount;
        this.customerEmail = customerEmail;
    }

    // ── Getters & Setters ──────────────────────────────────────────────────────
    public int getOrderId()                    { return orderId; }
    public void setOrderId(int orderId)        { this.orderId = orderId; }

    public String getName()                    { return name; }
    public void setName(String name)           { this.name = name; }

    public LocalDate getOrderDate()            { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public String getStatus()                  { return status; }
    public void setStatus(String status)       { this.status = status; }

    public int getQuantity()                   { return quantity; }
    public void setQuantity(int quantity)      { this.quantity = quantity; }

    public double getTotalAmount()             { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getCustomerEmail()           { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    @Override
    public String toString() {
        return "Order{orderId=" + orderId + ", name='" + name + "', orderDate=" + orderDate
                + ", status='" + status + "', quantity=" + quantity
                + ", totalAmount=" + totalAmount + ", customerEmail='" + customerEmail + "'}";
    }
}
