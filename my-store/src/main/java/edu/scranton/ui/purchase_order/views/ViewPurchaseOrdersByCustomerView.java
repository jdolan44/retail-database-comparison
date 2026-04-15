package edu.scranton.ui.purchase_order.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;

public class ViewPurchaseOrdersByCustomerView {
    private final Scanner scanner;

    public ViewPurchaseOrdersByCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCustomerId() {
        System.out.print("Enter the customer ID whose purchase orders you want to list: ");
        return scanner.nextLine();
    }

    public void displayPurchaseOrders(String customerId, List<PurchaseOrder> purchaseOrders) {
        System.out.println("Purchase orders for customer " + customerId + ":");
        for (PurchaseOrder order : purchaseOrders) {
            System.out.println(order);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
