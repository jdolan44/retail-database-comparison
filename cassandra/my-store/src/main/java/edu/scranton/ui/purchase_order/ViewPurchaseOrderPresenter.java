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
    private final Scanner scanner;
    private final ViewPurchaseOrderView viewPurchaseOrderView;

    public ViewPurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewPurchaseOrderView = new ViewPurchaseOrderView();
    }

    public void begin() {
        PromptDialogs.section("View purchase order");
        Optional<String> orderId = PurchaseOrderIdPrompt.readExistingPurchaseOrderId(service, scanner);
        if (orderId.isEmpty()) {
            viewPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        Optional<PurchaseOrder> order = service.getPurchaseOrderById(orderId.get());
        if (order.isPresent()) {
            List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId.get());
            PromptDialogs.subheading("Order details");
            viewPurchaseOrderView.displayPurchaseOrder(service, order.get(), lineItems);
        } else {
            viewPurchaseOrderView.displayMessage("Purchase order not found.");
        }
    }
}
