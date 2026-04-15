package edu.scranton.ui.purchase_order;

import java.util.Scanner;

import edu.scranton.entity.Customer;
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
        Customer customer = service.getCustomerById(customerId);
        if (customer == null) {
            addPurchaseOrderView.displayMessage("Customer with ID " + customerId + " not found.");
            return;
        }
        try {
            PurchaseOrder purchaseOrder = new PurchaseOrder(customerId, addPurchaseOrderView.getOrderDate());
            if (service.addPurchaseOrder(purchaseOrder)) {
                addPurchaseOrderView.displayMessage(
                        "Purchase order added successfully! New order ID: " + purchaseOrder.getId());
            } else {
                addPurchaseOrderView.displayMessage("Purchase order could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addPurchaseOrderView.displayMessage(e.getMessage());
        }
    }
}
