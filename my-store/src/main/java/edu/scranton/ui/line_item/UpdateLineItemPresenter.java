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
        LineItem existing = service.getLineItem(orderId, lineNumber);
        if (existing == null) {
            updateLineItemView.displayMessage(
                    "Line item not found for order " + orderId + " and line number " + lineNumber + ".");
            return;
        }
        int newQty = updateLineItemView.getNewQuantity();
        LineItem updated = new LineItem(orderId, lineNumber, existing.getProductId(), newQty);
        service.updateLineItem(updated);
        updateLineItemView.displayMessage("Line item updated successfully.");
    }
}
