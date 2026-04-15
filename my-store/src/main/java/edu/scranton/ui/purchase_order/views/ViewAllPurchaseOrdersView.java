package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;

public class ViewAllPurchaseOrdersView {

    public ViewAllPurchaseOrdersView() { }

    public void displayPurchaseOrders(List<PurchaseOrder> purchaseOrders) {
        System.out.println("All Purchase Orders:");
        for (PurchaseOrder order : purchaseOrders) {
            System.out.println(order);
        }
    }
}
