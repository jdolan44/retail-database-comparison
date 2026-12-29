package edu.scranton.ui.purchase_order;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.UpdatePurchaseOrderView;

public class UpdatePurchaseOrderPresenter {
    private final Service service;
    private final Scanner scanner;
    private final UpdatePurchaseOrderView updatePurchaseOrderView;

    public UpdatePurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.updatePurchaseOrderView = new UpdatePurchaseOrderView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Update purchase order");
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner);
        if (orderId.isEmpty()) {
            updatePurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        Optional<PurchaseOrder> existing = service.getPurchaseOrderById(orderId.get());
        if (existing.isEmpty()) {
            updatePurchaseOrderView.displayMessage("Purchase order not found.");
            return;
        }
        try {
            PurchaseOrder updated = new PurchaseOrder(
                    orderId.get(), existing.get().getCustomerId(), updatePurchaseOrderView.getNewOrderDate());
            if (service.updatePurchaseOrder(updated)) {
                updatePurchaseOrderView.displayMessage("Purchase order updated successfully.");
            } else {
                updatePurchaseOrderView.displayMessage("Purchase order could not be updated.");
            }
        } catch (IllegalArgumentException illegalArgumentException) {
            updatePurchaseOrderView.displayMessage(illegalArgumentException.getMessage());
        }
    }
}
