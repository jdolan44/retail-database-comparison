package edu.scranton.ui;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;

public final class CatalogSelectionPrompt {
    private CatalogSelectionPrompt() { }

    public static <T> Optional<T> selectFromCatalog(Scanner scanner, String catalogLabel, String itemLabel,
            List<T> items) {
        if (items.isEmpty()) {
            System.out.println("(No " + catalogLabel.toLowerCase() + " available.)");
            return Optional.empty();
        }

        PromptDialogs.subheading(catalogLabel);
        for (int index = 0; index < items.size(); index++) {
            System.out.println((index + 1) + ": " + compactLabel(items.get(index)));
        }
        System.out.println("Enter the number of the " + itemLabel + " you want to choose, or \"q\" to cancel.");

        while (true) {
            System.out.print(itemLabel + " number: ");
            String input = scanner.nextLine().trim();
            if (PromptDialogs.isCancel(input)) {
                System.out.println();
                return Optional.empty();
            }
            if (input.isEmpty()) {
                System.out.println(itemLabel + " number cannot be blank.");
                continue;
            }
            try {
                int selection = Integer.parseInt(input);
                if (selection >= 1 && selection <= items.size()) {
                    System.out.println();
                    return Optional.of(items.get(selection - 1));
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Invalid choice. Please enter 1 through " + items.size() + ".");
        }
    }

    private static String compactLabel(Object item) {
        if (item instanceof Product product) {
            return product.getName() + " ($" + String.format("%.2f", product.getPrice()) + ") [" + product.getId() + "]";
        }
        if (item instanceof Customer customer) {
            return customer.getName() + " - " + customer.getAddress() + " [" + customer.getId() + "]";
        }
        if (item instanceof PurchaseOrder order) {
            return "Order " + order.getId() + " | customer " + order.getCustomerId() + " | " + order.getOrderDate();
        }
        if (item instanceof LineItem lineItem) {
            return "Line " + lineItem.getLineNumber() + " | product " + lineItem.getProductId()
                    + " | qty " + lineItem.getQuantity();
        }
        return String.valueOf(item);
    }

}
