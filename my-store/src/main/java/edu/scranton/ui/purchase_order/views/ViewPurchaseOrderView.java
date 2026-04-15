package edu.scranton.ui.purchase_order.views;

import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;

public class ViewPurchaseOrderView {
    private final Scanner scanner;

    public ViewPurchaseOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter the ID of the purchase order you want to view: ");
        return scanner.nextLine();
    }

    public void displayPurchaseOrder(PurchaseOrder purchaseOrder) {
        System.out.println(purchaseOrder);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
