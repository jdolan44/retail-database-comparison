package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.line_item.views.ViewLineItemsForOrderView;
import edu.scranton.ui.purchase_order.PurchaseOrderIdPrompt;

public class ViewLineItemsForOrderPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewLineItemsForOrderView viewLineItemsForOrderView;

    public ViewLineItemsForOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewLineItemsForOrderView = new ViewLineItemsForOrderView();
    }

    public void begin() {
        PromptDialogs.section("Line items for order");
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner);
        if (orderId.isEmpty()) {
            viewLineItemsForOrderView.displayMessage("Cancelled.");
            return;
        }
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId.get());
        if (lineItems == null || lineItems.isEmpty()) {
            viewLineItemsForOrderView.displayMessage("(No line items for this order.)");
            return;
        }
        PromptDialogs.subheading("Line items");
        viewLineItemsForOrderView.displayRows(service, lineItems);
    }
}
