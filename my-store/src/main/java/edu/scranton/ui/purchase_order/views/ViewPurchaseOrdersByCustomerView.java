package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;

public class ViewPurchaseOrdersByCustomerView {
    public ViewPurchaseOrdersByCustomerView() {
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
