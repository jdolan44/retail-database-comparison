package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.ViewPurchaseOrderView;

public class ViewPurchaseOrderPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewPurchaseOrderView viewPurchaseOrderView;

    public ViewPurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewPurchaseOrderView = new ViewPurchaseOrderView();
    }

    public void begin() {
        PromptDialogs.section("View purchase order");
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            viewPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        String id = orderId.get();
        Optional<PurchaseOrder> order = service.getPurchaseOrderById(id);
        if (order.isPresent()) {
            viewPurchaseOrderView.displayPurchaseOrder(order.get());
            List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(id);
            PromptDialogs.subheading("Line items");
            viewPurchaseOrderView.displayLineItems(lineItems);
        } else {
            viewPurchaseOrderView.displayMessage("Purchase order with ID " + id + " not found.");
        }
    }
}
