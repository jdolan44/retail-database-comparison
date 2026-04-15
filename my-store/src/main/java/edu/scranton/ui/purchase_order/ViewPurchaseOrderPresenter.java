package edu.scranton.ui.purchase_order;

import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.purchase_order.views.ViewPurchaseOrderView;

public class ViewPurchaseOrderPresenter {
    private final Service service;
    private final ViewPurchaseOrderView viewPurchaseOrderView;

    public ViewPurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewPurchaseOrderView = new ViewPurchaseOrderView(scanner);
    }

    public void begin() {
        String id = viewPurchaseOrderView.getPurchaseOrderId();
        PurchaseOrder order = service.getPurchaseOrderById(id);
        if (order != null) {
            viewPurchaseOrderView.displayPurchaseOrder(order);
        } else {
            viewPurchaseOrderView.displayMessage("Purchase order with ID " + id + " not found.");
        }
    }
}
