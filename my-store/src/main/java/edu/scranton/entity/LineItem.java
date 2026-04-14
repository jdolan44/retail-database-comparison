package edu.scranton.entity;

public class LineItem {
    private final String orderId;
    private final int lineNumber;
    private final String productId;
    private int quantity;

    public LineItem(String product, int quantity) {
        this.orderId = null;
        this.lineNumber = 0;
        this.productId = product;
        this.quantity = quantity;
    }

    public LineItem(String orderId, int lineNumber, String productId, int quantity) {
        this.orderId = orderId;
        this.lineNumber = lineNumber;
        this.productId = productId;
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
        this.quantity = newQuantity;
    }

}