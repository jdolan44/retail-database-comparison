package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;

public class ViewPurchaseOrdersByCustomerView {

    public void displayOrderWithLineItems(Service service, PurchaseOrder order, List<LineItem> lineItems) {
        EntityDisplay.printPurchaseOrderWithLineItems(service, order, lineItems);
        System.out.println();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
