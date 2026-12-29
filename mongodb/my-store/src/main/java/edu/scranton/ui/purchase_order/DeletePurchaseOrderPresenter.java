package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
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
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            deletePurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        String id = orderId.get();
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
