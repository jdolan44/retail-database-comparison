package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.line_item.views.ViewLineItemView;

public class ViewLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewLineItemView viewLineItemView;

    public ViewLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewLineItemView = new ViewLineItemView(scanner);
    }

    public void begin() {
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            viewLineItemView.displayMessage("Cancelled.");
            return;
        }
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId.get());
        if (lineItems == null || lineItems.isEmpty()) {
            viewLineItemView.displayMessage("(No line items for this order.)");
            return;
        }
        Optional<LineItem> selectedLineItem = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog",
                "line item", lineItems);
        if (selectedLineItem.isEmpty()) {
            viewLineItemView.displayMessage("Cancelled.");
            return;
        }
        viewLineItemView.displayLineItem(selectedLineItem.get());
    }
}
