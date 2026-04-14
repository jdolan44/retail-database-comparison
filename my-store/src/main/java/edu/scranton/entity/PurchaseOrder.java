package edu.scranton.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class PurchaseOrder {
    private final String id;
    private final String customerId;
    private LocalDateTime orderDate;

    public PurchaseOrder(String customerId, LocalDateTime orderDate) {
        this.id = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.orderDate = orderDate;
    }

    public PurchaseOrder(String id, String customerId, LocalDateTime orderDate) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
    }

    public String getId() {
        return this.id;
    }

    public String getCustomerId() {
        return this.customerId;
    }

    public LocalDateTime getOrderDate() {
        return this.orderDate;
    }

    public void setOrderDate(LocalDateTime newOrderDate) {
        this.orderDate = newOrderDate;
    }

    @Override
    public String toString() {
        return "PurchaseOrder{id='" + id + "', customerId='" + customerId + "', orderDate=" + orderDate + "}";
    }
}
