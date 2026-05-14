package edu.scranton.ui.purchase_order;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.DeletePurchaseOrderView;

public class DeletePurchaseOrderPresenter {
    private final Service service;
    private final DeletePurchaseOrderView deletePurchaseOrderView;

    public DeletePurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.deletePurchaseOrderView = new DeletePurchaseOrderView(scanner);
    }

    public void begin() {
        String id = deletePurchaseOrderView.getPurchaseOrderId();
        if (PromptDialogs.isCancel(id)) {
            deletePurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        if (id.isBlank()) {
            deletePurchaseOrderView.displayMessage("Purchase order ID cannot be blank.");
            return;
        }
        if (service.getPurchaseOrderById(id).isEmpty()) {
            deletePurchaseOrderView.displayMessage("Purchase order with ID " + id + " not found.");
            return;
        }
        if (service.deletePurchaseOrder(id)) {
            deletePurchaseOrderView.displayMessage("Purchase order deleted successfully!");
        } else {
            deletePurchaseOrderView.displayMessage("Purchase order could not be deleted.");
        }
    }
}
