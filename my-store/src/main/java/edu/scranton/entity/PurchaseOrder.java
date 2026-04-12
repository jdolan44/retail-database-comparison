package edu.scranton.entity;

import java.time.LocalDateTime;

public class PurchaseOrder {
    private int id;
    private int customerId;
    private LocalDateTime orderDate;
    
    public PurchaseOrder() {}

    public PurchaseOrder(int id, int customerId, LocalDateTime orderDate) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int newId) {
        this.id = newId;
    }

    public int getCustomerId() {
        return this.customerId;
    }

    public void setCustomerId(int newCustomerId) {
        this.customerId = newCustomerId;
    }

    public LocalDateTime getOrderDate() {
        return this.orderDate;
    }

    public void setOrderDate(LocalDateTime newOrderDate) {
        this.orderDate = newOrderDate;
    }
}
