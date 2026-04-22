package edu.scranton.ui.purchase_order;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.ViewAllPurchaseOrdersView;

public final class PurchaseOrderIdPrompt {

    private PurchaseOrderIdPrompt() { }

    public static Optional<String> readExistingPurchaseOrderId(Service service, Scanner scanner, boolean offerInitialCatalog) {
        ViewAllPurchaseOrdersView catalogView = new ViewAllPurchaseOrdersView();
        if (offerInitialCatalog && PromptDialogs.askYesNo(scanner,
                "Show all purchase orders before you enter an ID? (y/n): ")) {
            PromptDialogs.subheading("Catalog");
            catalogView.displayRows(service.getAllPurchaseOrders());
        }
        System.out.println("Enter a purchase order ID. Type \"list\" to show all orders. Type \"q\" to cancel.");
        while (true) {
            System.out.print("Purchase order ID: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("q") || line.equalsIgnoreCase("quit")) {
                return Optional.empty();
            }
            if (line.isEmpty()) {
                System.out.println("Purchase order ID cannot be blank.");
                continue;
            }
            if (line.equalsIgnoreCase("list")) {
                PromptDialogs.subheading("Catalog");
                catalogView.displayRows(service.getAllPurchaseOrders());
                continue;
            }
            if (service.getPurchaseOrderById(line) != null) {
                return Optional.of(line);
            }
            System.out.println("No purchase order found with that ID.");
        }
    }
}
