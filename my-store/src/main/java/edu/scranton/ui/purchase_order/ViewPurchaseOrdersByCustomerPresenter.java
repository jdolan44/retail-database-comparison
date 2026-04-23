package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.ViewPurchaseOrdersByCustomerView;

public class ViewPurchaseOrdersByCustomerPresenter {
    private final Service service;
    private final ViewPurchaseOrdersByCustomerView view;

    public ViewPurchaseOrdersByCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.view = new ViewPurchaseOrdersByCustomerView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Purchase orders by customer");
        String customerId = view.getCustomerId();
        if (PromptDialogs.isCancel(customerId)) {
            view.displayMessage("Cancelled.");
            return;
        }
        if (customerId.isBlank()) {
            view.displayMessage("Customer ID cannot be blank.");
            return;
        }
        Optional<Customer> customer = service.getCustomerById(customerId);
        if (customer.isEmpty()) {
            view.displayMessage("Customer with ID " + customerId + " not found.");
            return;
        }
        List<PurchaseOrder> orders = service.getPurchaseOrdersByCustomerId(customerId);
        if (orders.isEmpty()) {
            view.displayMessage("(No purchase orders for this customer.)");
            return;
        }
        PromptDialogs.subheading("Orders and line items");
        for (PurchaseOrder order : orders) {
            List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(order.getId());
            view.displayOrderWithLineItems(order, lineItems);
        }
    }
}
