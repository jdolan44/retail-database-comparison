package edu.scranton.ui.line_item;

import java.util.Scanner;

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
        service.deleteLineItem(orderId, lineNumber);
        deleteLineItemView.displayMessage("Line item deleted successfully!");
    }
}
