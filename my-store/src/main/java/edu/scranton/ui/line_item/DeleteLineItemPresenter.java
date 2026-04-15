package edu.scranton.ui.line_item;

import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.DeleteLineItemView;

public class DeleteLineItemPresenter {
    private final Service service;
    private final DeleteLineItemView deleteLineItemView;

    public DeleteLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.deleteLineItemView = new DeleteLineItemView(scanner);
    }

    public void begin() {
        String orderId = deleteLineItemView.getPurchaseOrderId();
        int lineNumber = deleteLineItemView.getLineNumber();
        LineItem existingLineItem = service.getLineItem(orderId, lineNumber);
        if (existingLineItem == null) {
            deleteLineItemView.displayMessage(
                    "Line item not found for order " + orderId + " and line number " + lineNumber + ".");
            return;
        }
        if (service.deleteLineItem(orderId, lineNumber)) {
            deleteLineItemView.displayMessage("Line item deleted successfully!");
        } else {
            deleteLineItemView.displayMessage("Line item could not be deleted.");
        }
    }
}
