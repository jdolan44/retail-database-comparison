package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.CustomerIdPrompt;
import edu.scranton.ui.purchase_order.views.ViewPurchaseOrdersByCustomerView;

public class ViewPurchaseOrdersByCustomerPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewPurchaseOrdersByCustomerView view;

    public ViewPurchaseOrdersByCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.view = new ViewPurchaseOrdersByCustomerView();
    }

    public void begin() {
        PromptDialogs.section("Purchase orders by customer");
        Optional<String> customerId = CustomerIdPrompt.readExistingCustomerId(service, scanner);
        if (customerId.isEmpty()) {
            view.displayMessage("Cancelled.");
            return;
        }
        List<PurchaseOrder> orders = service.getPurchaseOrdersByCustomerId(customerId.get());
        if (orders.isEmpty()) {
            view.displayMessage("(No purchase orders for this customer.)");
            return;
        }
        PromptDialogs.subheading("Orders and line items");
        for (PurchaseOrder order : orders) {
            List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(order.getId());
            view.displayOrderWithLineItems(service, order, lineItems);
        }
    }
}
