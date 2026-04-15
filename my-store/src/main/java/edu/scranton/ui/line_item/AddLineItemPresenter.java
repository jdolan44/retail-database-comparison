package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.AddLineItemView;

public class AddLineItemPresenter {
    private final Service service;
    private final AddLineItemView addLineItemView;

    public AddLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.addLineItemView = new AddLineItemView(scanner);
    }

    public void begin() {
        String orderId = addLineItemView.getPurchaseOrderId();
        PurchaseOrder purchaseOrder = service.getPurchaseOrderById(orderId);
        if (purchaseOrder == null) {
            addLineItemView.displayMessage("Purchase order with ID " + orderId + " not found.");
            return;
        }
        String productId = addLineItemView.getProductId();
        if (service.getProductById(productId) == null) {
            addLineItemView.displayMessage("Product with ID " + productId + " not found.");
            return;
        }
        int quantity = addLineItemView.getQuantity();
        int nextAvailableLineNumber = nextLineNumber(orderId);
        try {
            LineItem lineItem = new LineItem(orderId, nextAvailableLineNumber, productId, quantity);
            if (service.addLineItem(lineItem)) {
                addLineItemView.displayMessage(
                        "Line item added successfully at line number " + nextAvailableLineNumber + ".");
            } else {
                addLineItemView.displayMessage("Line item could not be saved.");
            }
        } catch (IllegalArgumentException illegalArgumentException) {
            addLineItemView.displayMessage(illegalArgumentException.getMessage());
        }
    }

    private int nextLineNumber(String orderId) {
        List<LineItem> existing = service.getLineItemsForPurchaseOrder(orderId);
        if (existing == null || existing.isEmpty()) {
            return 1;
        }
        int maxLineNumber = 0;
        for (LineItem existingLineItem : existing) {
            int currentLineNumber = existingLineItem.getLineNumber();
            if (currentLineNumber > maxLineNumber) {
                maxLineNumber = currentLineNumber;
            }
        }
        return maxLineNumber + 1;
    }
}
