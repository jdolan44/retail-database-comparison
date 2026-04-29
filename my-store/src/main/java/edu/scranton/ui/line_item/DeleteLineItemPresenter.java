package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.line_item.views.DeleteLineItemView;

public class DeleteLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final DeleteLineItemView deleteLineItemView;

    public DeleteLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.deleteLineItemView = new DeleteLineItemView(scanner);
    }

    public void begin() {
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            deleteLineItemView.displayMessage("Cancelled.");
            return;
        }
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId.get());
        if (lineItems == null || lineItems.isEmpty()) {
            deleteLineItemView.displayMessage("(No line items for this order.)");
            return;
        }
        Optional<LineItem> selectedLineItem = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog",
                "line item", lineItems);
        if (selectedLineItem.isEmpty()) {
            deleteLineItemView.displayMessage("Cancelled.");
            return;
        }
        int lineNumber = selectedLineItem.get().getLineNumber();
        if (service.deleteLineItem(orderId.get(), lineNumber)) {
            deleteLineItemView.displayMessage("Line item deleted successfully!");
        } else {
            deleteLineItemView.displayMessage("Line item could not be deleted.");
        }
    }
}
