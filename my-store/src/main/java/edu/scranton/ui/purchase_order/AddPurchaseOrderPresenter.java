package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.transfer.NewPurchaseOrderData;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.CustomerIdPrompt;
import edu.scranton.ui.line_item.LineNumberPrompt;
import edu.scranton.ui.line_item.ProductIdPrompt;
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
        Optional<String> customerIdOpt = CustomerIdPrompt.readExistingCustomerId(service, scanner);
        if (customerIdOpt.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        String customerId = customerIdOpt.get();
        try {
            NewPurchaseOrderData newPurchaseOrderData = new NewPurchaseOrderData(customerId, addPurchaseOrderView.getOrderDate());
            Optional<PurchaseOrder> savedPurchaseOrder = service.addPurchaseOrder(newPurchaseOrderData);
            if (savedPurchaseOrder.isPresent()) {
                PurchaseOrder saved = savedPurchaseOrder.get();
                addPurchaseOrderView.displayMessage(
                        "Purchase order added successfully! " + EntityDisplay.purchaseOrderDetail(service, saved));
                if (PromptDialogs.askYesNo(scanner, "Manage line items for this order now? (y/n): ")) {
                    manageLineItemsForOrder(saved.getId());
                }
            } else {
                addPurchaseOrderView.displayMessage("Purchase order could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addPurchaseOrderView.displayMessage(e.getMessage());
        }
    }

    private void manageLineItemsForOrder(String orderId) {
        PromptDialogs.section("Line items for this order");
        while (true) {
            List<LineItem> current = service.getLineItemsForPurchaseOrder(orderId);
            if (current.isEmpty()) {
                addPurchaseOrderView.displayMessage("(No line items yet.)");
            } else {
                PromptDialogs.subheading("Current line items");
                addPurchaseOrderView.displayRows(service, current);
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
        Optional<String> productId = ProductIdPrompt.readExistingProductId(service, scanner);
        if (productId.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        int quantity = addPurchaseOrderView.getLineItemQuantity();
        try {
            Optional<LineItem> saved = service.addLineItemToOrder(orderId, productId.get(), quantity);
            if (saved.isPresent()) {
                addPurchaseOrderView.displayMessage(
                        "Line item added: " + EntityDisplay.lineItemSummary(service, saved.get()));
            } else {
                addPurchaseOrderView.displayMessage("Line item could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addPurchaseOrderView.displayMessage(e.getMessage());
        }
    }

    private void updateLineItemOnOrder(String orderId) {
        Optional<Integer> lineNumber = LineNumberPrompt.readExistingLineNumber(service, scanner, orderId);
        if (lineNumber.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        Optional<LineItem> existing = service.getLineItem(orderId, lineNumber.get());
        if (existing.isEmpty()) {
            addPurchaseOrderView.displayMessage("Line item not found.");
            return;
        }
        int newQuantity = addPurchaseOrderView.getLineItemNewQuantity();
        try {
            LineItem updated = new LineItem(orderId, lineNumber.get(), existing.get().getProductId(), newQuantity);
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
        Optional<Integer> lineNumber = LineNumberPrompt.readExistingLineNumber(service, scanner, orderId);
        if (lineNumber.isEmpty()) {
            addPurchaseOrderView.displayMessage("Cancelled.");
            return;
        }
        Optional<LineItem> existing = service.getLineItem(orderId, lineNumber.get());
        if (existing.isEmpty()) {
            addPurchaseOrderView.displayMessage("Line item not found.");
            return;
        }
        if (service.deleteLineItem(orderId, lineNumber.get())) {
            addPurchaseOrderView.displayMessage("Line item deleted successfully.");
        } else {
            addPurchaseOrderView.displayMessage("Line item could not be deleted.");
        }
    }
}
