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
        PurchaseOrder order = service.getPurchaseOrderById(orderId);
        if (order == null) {
            addLineItemView.displayMessage("Purchase order with ID " + orderId + " not found.");
            return;
        }
        String productId = addLineItemView.getProductId();
        int quantity = addLineItemView.getQuantity();
        int lineNumber = nextLineNumber(orderId);

        LineItem lineItem = new LineItem(orderId, lineNumber, productId, quantity);
        service.addLineItem(lineItem);
        addLineItemView.displayMessage("Line item added successfully at line number " + lineNumber + ".");
    }

    private int nextLineNumber(String orderId) {
        List<LineItem> existing = service.getLineItemsForPurchaseOrder(orderId);
        if (existing == null || existing.isEmpty()) {
            return 1;
        }
        return existing.stream().mapToInt(LineItem::getLineNumber).max().orElse(0) + 1;
    }
}
