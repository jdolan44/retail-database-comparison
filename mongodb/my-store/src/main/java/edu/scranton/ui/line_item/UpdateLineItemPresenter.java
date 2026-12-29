package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.line_item.views.UpdateLineItemView;

public class UpdateLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final UpdateLineItemView updateLineItemView;

    public UpdateLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.updateLineItemView = new UpdateLineItemView(scanner);
    }

    public void begin() {
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            updateLineItemView.displayMessage("Cancelled.");
            return;
        }
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId.get());
        if (lineItems == null || lineItems.isEmpty()) {
            updateLineItemView.displayMessage("(No line items for this order.)");
            return;
        }
        Optional<LineItem> selectedLineItem = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog",
                "line item", lineItems);
        if (selectedLineItem.isEmpty()) {
            updateLineItemView.displayMessage("Cancelled.");
            return;
        }
        int lineNumber = selectedLineItem.get().getLineNumber();
        int newQuantity = updateLineItemView.getNewQuantity();
        try {
            LineItem updatedLineItem = new LineItem(
                    orderId.get(), lineNumber, selectedLineItem.get().getProductId(), newQuantity);
            if (service.updateLineItem(updatedLineItem)) {
                updateLineItemView.displayMessage("Line item updated successfully.");
            } else {
                updateLineItemView.displayMessage("Line item could not be updated.");
            }
        } catch (IllegalArgumentException illegalArgumentException) {
            updateLineItemView.displayMessage(illegalArgumentException.getMessage());
        }
    }
}
