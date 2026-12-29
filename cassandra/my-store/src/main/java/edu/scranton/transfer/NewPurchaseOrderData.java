package edu.scranton.transfer;

import java.time.LocalDateTime;

public record NewPurchaseOrderData(String customerId, LocalDateTime orderDate) {

    public NewPurchaseOrderData {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("customerId must not be null or blank");
        }
        if (orderDate == null) {
            throw new IllegalArgumentException("orderDate must not be null");
        }
        customerId = customerId.trim();
    }
}
