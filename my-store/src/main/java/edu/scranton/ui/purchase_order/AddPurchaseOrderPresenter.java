package edu.scranton.ui.purchase_order;

import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.purchase_order.views.AddPurchaseOrderView;

public class AddPurchaseOrderPresenter {
    private final Service service;
    private final AddPurchaseOrderView addPurchaseOrderView;

    public AddPurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.addPurchaseOrderView = new AddPurchaseOrderView(scanner);
    }

    public void begin() {
        String customerId = addPurchaseOrderView.getCustomerId();
        PurchaseOrder purchaseOrder = new PurchaseOrder(customerId, addPurchaseOrderView.getOrderDate());
        service.addPurchaseOrder(purchaseOrder);
        addPurchaseOrderView.displayMessage("Purchase order added successfully! New order ID: " + purchaseOrder.getId());
    }
}
