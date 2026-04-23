package edu.scranton.ui.line_item;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.product.views.ViewAllProductsView;

public final class ProductIdPrompt {

    private ProductIdPrompt() { }

    public static Optional<String> readExistingProductId(Service service, Scanner scanner, boolean offerInitialCatalog) {
        ViewAllProductsView catalogView = new ViewAllProductsView();
        if (offerInitialCatalog && PromptDialogs.askYesNo(scanner, "Show all products before you enter an ID? (y/n): ")) {
            PromptDialogs.subheading("Catalog");
            catalogView.displayRows(service.getAllProducts());
        }
        System.out.println("Enter a product ID from the catalog. Type \"list\" to show all products. Type \"q\" to cancel.");
        while (true) {
            System.out.print("Product ID: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("q") || line.equalsIgnoreCase("quit")) {
                return Optional.empty();
            }
            if (line.isEmpty()) {
                System.out.println("Product ID cannot be blank.");
                continue;
            }
            if (line.equalsIgnoreCase("list")) {
                PromptDialogs.subheading("Catalog");
                catalogView.displayRows(service.getAllProducts());
                continue;
            }
            if (service.getProductById(line).isPresent()) {
                return Optional.of(line);
            }
            System.out.println("No product found with that ID.");
        }
    }
}
