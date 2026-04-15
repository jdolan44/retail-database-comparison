package edu.scranton.entity;

public class LineItem {
    private final String orderId;
    private final int lineNumber;
    private final String productId;
    private int quantity;

    public LineItem(String orderId, int lineNumber, String productId, int quantity) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("orderId must not be null or blank");
        }
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be null or blank");
        }
        if (lineNumber <= 0) {
            throw new IllegalArgumentException("lineNumber must be positive");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        this.orderId = orderId.trim();
        this.lineNumber = lineNumber;
        this.productId = productId.trim();
        this.quantity = quantity;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    public String getProductId() {
        return this.productId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int newQuantity) {
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        this.quantity = newQuantity;
    }

    @Override
    public String toString() {
        return "LineItem{orderId='" + orderId + "', lineNumber=" + lineNumber
                + ", productId='" + productId + "', quantity=" + quantity + "}";
    }
}
