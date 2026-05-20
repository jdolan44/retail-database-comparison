package edu.scranton.ui.line_item;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.DeleteLineItemView;
import edu.scranton.ui.purchase_order.PurchaseOrderIdPrompt;

public class DeleteLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final DeleteLineItemView deleteLineItemView;

    public DeleteLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.deleteLineItemView = new DeleteLineItemView();
    }

    public void begin() {
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner);
        if (orderId.isEmpty()) {
            deleteLineItemView.displayMessage("Cancelled.");
            return;
        }
        Optional<Integer> lineNumber = LineNumberPrompt.readExistingLineNumber(service, scanner, orderId.get());
        if (lineNumber.isEmpty()) {
            deleteLineItemView.displayMessage("Cancelled.");
            return;
        }
        Optional<LineItem> existingLineItem = service.getLineItem(orderId.get(), lineNumber.get());
        if (existingLineItem.isEmpty()) {
            deleteLineItemView.displayMessage("Line item not found.");
            return;
        }
        if (service.deleteLineItem(orderId.get(), lineNumber.get())) {
            deleteLineItemView.displayMessage("Line item deleted successfully!");
        } else {
            deleteLineItemView.displayMessage("Line item could not be deleted.");
        }
    }
}
