package edu.scranton.ui.purchase_order.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.ui.PromptDialogs;

public class ViewPurchaseOrderView {
    private final Scanner scanner;

    public ViewPurchaseOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter the ID of the purchase order you want to view" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public void displayPurchaseOrder(PurchaseOrder purchaseOrder) {
        System.out.println(purchaseOrder);
    }

    public void displayLineItems(List<LineItem> lineItems) {
        if (lineItems == null || lineItems.isEmpty()) {
            System.out.println("(No line items for this order.)");
            return;
        }
        for (LineItem item : lineItems) {
            System.out.println("  " + item);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
