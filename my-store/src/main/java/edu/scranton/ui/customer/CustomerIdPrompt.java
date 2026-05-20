package edu.scranton.ui.customer;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.NumberedCatalogPrompt;
import edu.scranton.ui.PromptDialogs;

public final class CustomerIdPrompt {
    private CustomerIdPrompt() {
    }

    public static Optional<String> readExistingCustomerId(Service service, Scanner scanner) {
        List<Customer> customers = service.getAllCustomers();
        PromptDialogs.subheading("Customers");
        Optional<Customer> selectedCustomer = NumberedCatalogPrompt.readChoice(
                scanner,
                customers,
                EntityDisplay::customer,
                "(No customers.)",
                "Customer number");
        return selectedCustomer.map(Customer::getId);
    }
}
