package edu.scranton.ui.line_item;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.UpdateLineItemView;
import edu.scranton.ui.purchase_order.PurchaseOrderIdPrompt;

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
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner, true);
        if (orderId.isEmpty()) {
            updateLineItemView.displayMessage("Cancelled.");
            return;
        }
        int lineNumber = updateLineItemView.getLineNumber();
        LineItem existingLineItem = service.getLineItem(orderId.get(), lineNumber);
        if (existingLineItem == null) {
            updateLineItemView.displayMessage(
                    "Line item not found for order " + orderId.get() + " and line number " + lineNumber + ".");
            return;
        }
        int newQuantity = updateLineItemView.getNewQuantity();
        try {
            LineItem updatedLineItem = new LineItem(
                    orderId.get(), lineNumber, existingLineItem.getProductId(), newQuantity);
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
