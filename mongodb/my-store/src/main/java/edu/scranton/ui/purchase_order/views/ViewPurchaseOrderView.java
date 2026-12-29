package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;

public class ViewPurchaseOrderView {
    public ViewPurchaseOrderView() {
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
