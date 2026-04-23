package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.ViewPurchaseOrderView;

public class ViewPurchaseOrderPresenter {
    private final Service service;
    private final ViewPurchaseOrderView viewPurchaseOrderView;

    public ViewPurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewPurchaseOrderView = new ViewPurchaseOrderView(scanner);
    }

    public void begin() {
        PromptDialogs.section("View purchase order");
        String id = viewPurchaseOrderView.getPurchaseOrderId();
        if (PromptDialogs.isCancel(id)) {
            viewPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        if (id.isBlank()) {
            viewPurchaseOrderView.displayMessage("Purchase order ID cannot be blank.");
            return;
        }
        Optional<PurchaseOrder> order = service.getPurchaseOrderById(id);
        if (order.isPresent()) {
            viewPurchaseOrderView.displayPurchaseOrder(order.get());
            List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(id);
            PromptDialogs.subheading("Line items");
            viewPurchaseOrderView.displayLineItems(lineItems);
        } else {
            viewPurchaseOrderView.displayMessage("Purchase order with ID " + id + " not found.");
        }
    }
}
