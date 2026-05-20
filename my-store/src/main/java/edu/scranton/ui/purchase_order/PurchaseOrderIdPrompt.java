package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.NumberedCatalogPrompt;
import edu.scranton.ui.PromptDialogs;

public final class PurchaseOrderIdPrompt {

    private PurchaseOrderIdPrompt() {
    }

    public static Optional<String> readExistingPurchaseOrderId(Service service, Scanner scanner) {
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        PromptDialogs.subheading("Purchase orders");
        Optional<PurchaseOrder> selectedOrder = NumberedCatalogPrompt.readChoice(
                scanner,
                purchaseOrders,
                order -> EntityDisplay.purchaseOrderSummary(service, order),
                "(No purchase orders.)",
                "Order number");
        return selectedOrder.map(PurchaseOrder::getId);
    }
}
