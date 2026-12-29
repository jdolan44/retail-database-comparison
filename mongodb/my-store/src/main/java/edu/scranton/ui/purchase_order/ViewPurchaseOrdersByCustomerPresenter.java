package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.PromptDialogs;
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
        List<Customer> customers = service.getAllCustomers();
        Optional<String> customerIdOpt = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "customer",
                customers).map(Customer::getId);
        if (customerIdOpt.isEmpty()) {
            view.displayMessage("Cancelled.");
            return;
        }
        String customerId = customerIdOpt.get();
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
