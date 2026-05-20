package edu.scranton.ui.line_item;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.line_item.views.ViewLineItemView;
import edu.scranton.ui.purchase_order.PurchaseOrderIdPrompt;

public class ViewLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewLineItemView viewLineItemView;

    public ViewLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewLineItemView = new ViewLineItemView();
    }

    public void begin() {
        PromptDialogs.section("View line item");
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner);
        if (orderId.isEmpty()) {
            viewLineItemView.displayMessage("Cancelled.");
            return;
        }
        Optional<Integer> lineNumber = LineNumberPrompt.readExistingLineNumber(service, scanner, orderId.get());
        if (lineNumber.isEmpty()) {
            viewLineItemView.displayMessage("Cancelled.");
            return;
        }
        Optional<LineItem> lineItem = service.getLineItem(orderId.get(), lineNumber.get());
        if (lineItem.isPresent()) {
            PromptDialogs.subheading("Line item");
            viewLineItemView.displayLineItem(EntityDisplay.lineItemSummary(service, lineItem.get()));
        } else {
            viewLineItemView.displayMessage("Line item not found.");
        }
    }
}
