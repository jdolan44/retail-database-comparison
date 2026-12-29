package edu.scranton.ui.purchase_order;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.DeletePurchaseOrderView;

public class DeletePurchaseOrderPresenter {
    private final Service service;
    private final Scanner scanner;
    private final DeletePurchaseOrderView deletePurchaseOrderView;

    public DeletePurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.deletePurchaseOrderView = new DeletePurchaseOrderView();
    }

    public void begin() {
        PromptDialogs.section("Delete purchase order");
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner);
        if (orderId.isEmpty()) {
            deletePurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        if (service.deletePurchaseOrder(orderId.get())) {
            deletePurchaseOrderView.displayMessage("Purchase order deleted successfully!");
        } else {
            deletePurchaseOrderView.displayMessage("Purchase order could not be deleted.");
        }
    }
}
