package edu.scranton.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class PurchaseOrder {
    private final String id;
    private final String customerId;
    private LocalDateTime orderDate;

    public PurchaseOrder(String customerId, LocalDateTime orderDate) {
        this.id = UUID.randomUUID().toString();
        this.customerId = requireNonBlank(customerId, "customerId");
        this.orderDate = requireNonNull(orderDate, "orderDate");
    }

    public PurchaseOrder(String id, String customerId, LocalDateTime orderDate) {
        this.id = requireNonBlank(id, "id");
        this.customerId = requireNonBlank(customerId, "customerId");
        this.orderDate = requireNonNull(orderDate, "orderDate");
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
        return value.trim();
    }

    private static LocalDateTime requireNonNull(LocalDateTime value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " must not be null");
        }
        return value;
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
        this.orderDate = requireNonNull(newOrderDate, "orderDate");
    }

    @Override
    public String toString() {
        return "PurchaseOrder{id='" + id + "', customerId='" + customerId + "', orderDate=" + orderDate + "}";
    }
}
