package edu.scranton.ui.line_item.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.LineItem;

public class ViewLineItemsForOrderView {
    private final Scanner scanner;

    public ViewLineItemsForOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter purchase order ID to list line items for: ");
        return scanner.nextLine();
    }

    public void displayLineItems(List<LineItem> lineItems) {
        System.out.println("Line items for this order:");
        for (LineItem item : lineItems) {
            System.out.println(item);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
