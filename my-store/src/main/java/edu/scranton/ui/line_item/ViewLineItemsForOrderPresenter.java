package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.line_item.views.ViewLineItemsForOrderView;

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
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            viewLineItemsForOrderView.displayMessage("Cancelled.");
            return;
        }
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId.get());
        if (lineItems == null || lineItems.isEmpty()) {
            viewLineItemsForOrderView.displayMessage("(No line items for this order.)");
            return;
        }
        PromptDialogs.subheading("Rows");
        viewLineItemsForOrderView.displayRows(lineItems);
    }
}
