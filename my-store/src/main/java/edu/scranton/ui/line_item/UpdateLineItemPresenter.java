package edu.scranton.ui.line_item;

import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.UpdateLineItemView;

public class UpdateLineItemPresenter {
    private final Service service;
    private final UpdateLineItemView updateLineItemView;

    public UpdateLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.updateLineItemView = new UpdateLineItemView(scanner);
    }

    public void begin() {
        String orderId = updateLineItemView.getPurchaseOrderId();
        int lineNumber = updateLineItemView.getLineNumber();
        LineItem existingLineItem = service.getLineItem(orderId, lineNumber);
        if (existingLineItem == null) {
            updateLineItemView.displayMessage(
                    "Line item not found for order " + orderId + " and line number " + lineNumber + ".");
            return;
        }
        int newQuantity = updateLineItemView.getNewQuantity();
        try {
            LineItem updatedLineItem = new LineItem(
                    orderId, lineNumber, existingLineItem.getProductId(), newQuantity);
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
