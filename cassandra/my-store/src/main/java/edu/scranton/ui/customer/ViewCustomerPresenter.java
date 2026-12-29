package edu.scranton.ui.customer;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.views.ViewCustomerView;

public class ViewCustomerPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewCustomerView viewCustomerView;

    public ViewCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewCustomerView = new ViewCustomerView();
    }

    public void begin() {
        PromptDialogs.section("View customer");
        Optional<String> customerId = CustomerIdPrompt.readExistingCustomerId(service, scanner);
        if (customerId.isEmpty()) {
            viewCustomerView.displayMessage("Cancelled.");
            return;
        }
        Optional<Customer> customer = service.getCustomerById(customerId.get());
        if (customer.isPresent()) {
            viewCustomerView.displayCustomer(customer.get());
        } else {
            viewCustomerView.displayMessage("Customer not found.");
        }
    }
}
