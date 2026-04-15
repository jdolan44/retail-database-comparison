package edu.scranton.ui.line_item;

import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.ViewLineItemView;

public class ViewLineItemPresenter {
    private final Service service;
    private final ViewLineItemView viewLineItemView;

    public ViewLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewLineItemView = new ViewLineItemView(scanner);
    }

    public void begin() {
        String orderId = viewLineItemView.getPurchaseOrderId();
        int lineNumber = viewLineItemView.getLineNumber();
        LineItem item = service.getLineItem(orderId, lineNumber);
        if (item != null) {
            viewLineItemView.displayLineItem(item);
        } else {
            viewLineItemView.displayMessage(
                    "Line item not found for order " + orderId + " and line number " + lineNumber + ".");
        }
    }
}
