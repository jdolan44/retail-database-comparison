package edu.scranton.ui.purchase_order.views;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;

public class ViewAllPurchaseOrdersView {

    public void displayRows(List<PurchaseOrder> purchaseOrders) {
        for (PurchaseOrder order : purchaseOrders) {
            System.out.println(order);
        }
    }
}
