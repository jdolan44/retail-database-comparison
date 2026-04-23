package edu.scranton.ui.line_item;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.ViewLineItemView;
import edu.scranton.ui.purchase_order.PurchaseOrderIdPrompt;

public class ViewLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewLineItemView viewLineItemView;

    public ViewLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewLineItemView = new ViewLineItemView(scanner);
    }

    public void begin() {
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner, true);
        if (orderId.isEmpty()) {
            viewLineItemView.displayMessage("Cancelled.");
            return;
        }
        int lineNumber = viewLineItemView.getLineNumber();
        Optional<LineItem> lineItem = service.getLineItem(orderId.get(), lineNumber);
        if (lineItem.isPresent()) {
            viewLineItemView.displayLineItem(lineItem.get());
        } else {
            viewLineItemView.displayMessage("Line item not found for order " + orderId.get() + " line " + lineNumber + ".");
        }
    }
}
