package edu.scranton.ui.purchase_order.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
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

    public void displayOrderWithLineItems(PurchaseOrder order, List<LineItem> lineItems) {
        System.out.println(order);
        System.out.println("  Line items:");
        if (lineItems == null || lineItems.isEmpty()) {
            System.out.println("    (None.)");
            return;
        }
        for (LineItem item : lineItems) {
            System.out.println("    " + item);
        }
        System.out.println();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
