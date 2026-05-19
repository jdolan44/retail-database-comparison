package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;

public class ViewPurchaseOrderView {

    public void displayPurchaseOrder(Service service, PurchaseOrder purchaseOrder, List<LineItem> lineItems) {
        EntityDisplay.printPurchaseOrderWithLineItems(service, purchaseOrder, lineItems);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
