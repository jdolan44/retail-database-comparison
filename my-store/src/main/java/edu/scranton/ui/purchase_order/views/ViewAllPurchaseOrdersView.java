package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.menu.views.MenuInput;

public class ViewAllPurchaseOrdersView {

    public void displayRows(Service service, List<PurchaseOrder> purchaseOrders) {
        MenuInput.printNumberedList(purchaseOrders, order -> EntityDisplay.purchaseOrderSummary(service, order));
    }
}
