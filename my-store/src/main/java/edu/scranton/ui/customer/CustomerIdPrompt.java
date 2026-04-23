package edu.scranton.ui.customer;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.views.ViewAllCustomersView;

public final class CustomerIdPrompt {
    private CustomerIdPrompt() {
    }

    public static Optional<String> readExistingCustomerId(Service service, Scanner scanner,
            boolean offerInitialCatalog) {
        ViewAllCustomersView catalogView = new ViewAllCustomersView();
        if (offerInitialCatalog && PromptDialogs.askYesNo(scanner, "Show all customers before you enter an ID? (y/n): ")) {
            PromptDialogs.subheading("Catalog");
            catalogView.displayRows(service.getAllCustomers());
        }
        System.out.println("Enter a customer ID from the catalog. Type \"list\" to show all customers. Type \"q\" to cancel.");
        while (true) {
            System.out.print("Customer ID: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("q") || line.equalsIgnoreCase("quit")) {
                return Optional.empty();
            }
            if (line.isEmpty()) {
                System.out.println("Customer ID cannot be blank.");
                continue;
            }
            if (line.equalsIgnoreCase("list")) {
                PromptDialogs.subheading("Catalog");
                catalogView.displayRows(service.getAllCustomers());
                continue;
            }
            if (service.getCustomerById(line).isPresent()) {
                return Optional.of(line);
            }
            System.out.println("No customer found with that ID.");
        }
    }
}
