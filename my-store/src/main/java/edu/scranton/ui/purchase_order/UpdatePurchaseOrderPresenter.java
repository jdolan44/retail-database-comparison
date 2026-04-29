package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Scanner;
import java.util.Optional;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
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
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            updatePurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        String id = orderId.get();
        Optional<PurchaseOrder> existing = service.getPurchaseOrderById(id);
        if (existing.isEmpty()) {
            updatePurchaseOrderView.displayMessage("Purchase order with ID " + id + " not found.");
            return;
        }
        try {
            PurchaseOrder updated = new PurchaseOrder(id, existing.get().getCustomerId(), updatePurchaseOrderView.getNewOrderDate());
            if (service.updatePurchaseOrder(updated)) {
                updatePurchaseOrderView.displayMessage("Purchase order updated successfully.");
            } else {
                updatePurchaseOrderView.displayMessage("Purchase order could not be updated.");
            }
        } catch (IllegalArgumentException e) {
            updatePurchaseOrderView.displayMessage(e.getMessage());
        }
    }
}
