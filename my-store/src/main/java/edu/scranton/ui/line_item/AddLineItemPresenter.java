package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.CatalogSelectionPrompt;
import edu.scranton.ui.line_item.views.AddLineItemView;

public class AddLineItemPresenter {
    private final Service service;
    private final Scanner scanner;
    private final AddLineItemView addLineItemView;

    public AddLineItemPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.addLineItemView = new AddLineItemView(scanner);
    }

    public void begin() {
        List<PurchaseOrder> purchaseOrders = service.getAllPurchaseOrders();
        Optional<String> orderId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "purchase order",
                purchaseOrders).map(PurchaseOrder::getId);
        if (orderId.isEmpty()) {
            addLineItemView.displayMessage("Cancelled.");
            return;
        }
        List<Product> products = service.getAllProducts();
        Optional<String> productId = CatalogSelectionPrompt.selectFromCatalog(scanner, "Catalog", "product",
                products).map(Product::getId);
        if (productId.isEmpty()) {
            addLineItemView.displayMessage("Cancelled.");
            return;
        }
        int quantity = addLineItemView.getQuantity();
        try {
            Optional<LineItem> saved = service.addLineItemToOrder(orderId.get(), productId.get(), quantity);
            if (saved.isPresent()) {
                addLineItemView.displayMessage("Line item added successfully at line number " + saved.get().getLineNumber() + ".");
            } else {
                addLineItemView.displayMessage("Line item could not be saved.");
            }
        } catch (IllegalArgumentException illegalArgumentException) {
            addLineItemView.displayMessage(illegalArgumentException.getMessage());
        }
    }
}
