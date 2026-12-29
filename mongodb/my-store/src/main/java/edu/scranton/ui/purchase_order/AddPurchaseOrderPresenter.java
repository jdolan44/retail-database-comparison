package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.transfer.NewPurchaseOrderData;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.AddPurchaseOrderView;

public class AddPurchaseOrderPresenter {
    private final Service service;
    private final Scanner scanner;
    private final AddPurchaseOrderView addPurchaseOrderView;

    public AddPurchaseOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.addPurchaseOrderView = new AddPurchaseOrderView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Add purchase order");
        List<Customer> customers = service.getAllCustomers();
        Optional<String> customerIdOpt = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "customer",
                customers).map(Customer::getId);
        if (customerIdOpt.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        String customerId = customerIdOpt.get();
        try {
            NewPurchaseOrderData newPurchaseOrderData = new NewPurchaseOrderData(customerId, addPurchaseOrderView.getOrderDate());
            Optional<PurchaseOrder> savedPurchaseOrder = service.addPurchaseOrder(newPurchaseOrderData);
            if (savedPurchaseOrder.isPresent()) {
                String newOrderId = savedPurchaseOrder.get().getId();
                addPurchaseOrderView.displayMessage("Purchase order added successfully! New order ID: " + newOrderId);
                if (PromptDialogs.askYesNo(scanner, "Manage line items for this order now? (y/n): ")) {
                    manageLineItemsForOrder(newOrderId);
                }
            } else {
                addPurchaseOrderView.displayMessage("Purchase order could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addPurchaseOrderView.displayMessage(e.getMessage());
        }
    }

    private void manageLineItemsForOrder(String orderId) {
        PromptDialogs.section("Line items for order " + orderId);
        while (true) {
            List<LineItem> current = service.getLineItemsForPurchaseOrder(orderId);
            if (current.isEmpty()) {
                addPurchaseOrderView.displayMessage("(No line items yet.)");
            } else {
                PromptDialogs.subheading("Current line items");
                addPurchaseOrderView.displayRows(current);
            }
            int choice = addPurchaseOrderView.readLineItemManagementChoice();
            switch (choice) {
                case 1 -> addLineItemToOrder(orderId);
                case 2 -> updateLineItemOnOrder(orderId);
                case 3 -> deleteLineItemOnOrder(orderId);
                case 4 -> {
                    addPurchaseOrderView.displayMessage("Returning to purchase order menu.");
                    return;
                }
            }
        }
    }

    private void addLineItemToOrder(String orderId) {
        List<Product> products = service.getAllProducts();
        Optional<String> productId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "product",
                products).map(Product::getId);
        if (productId.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        int quantity = addPurchaseOrderView.getLineItemQuantity();
        try {
            Optional<LineItem> saved = service.addLineItemToOrder(orderId, productId.get(), quantity);
            if (saved.isPresent()) {
                addPurchaseOrderView.displayMessage("Line item added at line number " + saved.get().getLineNumber() + ".");
            } else {
                addPurchaseOrderView.displayMessage("Line item could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addPurchaseOrderView.displayMessage(e.getMessage());
        }
    }

    private void updateLineItemOnOrder(String orderId) {
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId);
        if (lineItems == null || lineItems.isEmpty()) {
            addPurchaseOrderView.displayMessage("(No line items for this order.)");
            return;
        }
        Optional<LineItem> selectedLineItem = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog",
                "line item", lineItems);
        if (selectedLineItem.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        int lineNumber = selectedLineItem.get().getLineNumber();
        int newQuantity = addPurchaseOrderView.getLineItemNewQuantity();
        try {
            LineItem updated = new LineItem(orderId, lineNumber, selectedLineItem.get().getProductId(), newQuantity);
            if (service.updateLineItem(updated)) {
                addPurchaseOrderView.displayMessage("Line item updated successfully.");
            } else {
                addPurchaseOrderView.displayMessage("Line item could not be updated.");
            }
        } catch (IllegalArgumentException e) {
            addPurchaseOrderView.displayMessage(e.getMessage());
        }
    }

    private void deleteLineItemOnOrder(String orderId) {
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId);
        if (lineItems == null || lineItems.isEmpty()) {
            addPurchaseOrderView.displayMessage("(No line items for this order.)");
            return;
        }
        Optional<LineItem> selectedLineItem = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog",
                "line item", lineItems);
        if (selectedLineItem.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        int lineNumber = selectedLineItem.get().getLineNumber();
        if (service.deleteLineItem(orderId, lineNumber)) {
            addPurchaseOrderView.displayMessage("Line item deleted successfully.");
        } else {
            addPurchaseOrderView.displayMessage("Line item could not be deleted.");
        }
    }
}
