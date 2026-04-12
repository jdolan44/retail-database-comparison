package edu.scranton.entity;

public class LineItem {
    private int orderId;
    private int lineNumber;
    private int productId;
    private int quantity;

    public LineItem() {}

    public LineItem(int orderId, int lineNumber, int productId, int quantity) {
        this.orderId = orderId;
        this.lineNumber = lineNumber;
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return this.orderId;
    }

    public void setOrderId(int newOrderId) {
        this.orderId = newOrderId;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    public void setLineNumber(int newLineNumebr) {
        this.lineNumber = newLineNumebr;
    }

    public int getProductId() {
        return this.productId;
    }

    public void setProductId(int newProductId) {
        this.productId = newProductId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int newQuantity) {
        this.quantity = newQuantity;
    }

}