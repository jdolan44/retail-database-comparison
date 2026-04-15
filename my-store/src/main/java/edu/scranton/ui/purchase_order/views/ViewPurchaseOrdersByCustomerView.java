package edu.scranton.ui.purchase_order.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.ui.PromptDialogs;

public class ViewPurchaseOrdersByCustomerView {
    private final Scanner scanner;

    public ViewPurchaseOrdersByCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCustomerId() {
        System.out.print("Enter the customer ID whose purchase orders you want to list" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public void displayRows(List<PurchaseOrder> purchaseOrders) {
        for (PurchaseOrder order : purchaseOrders) {
            System.out.println(order);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
