package edu.scranton.ui.customer;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.customer.views.UpdateCustomerView;

public class UpdateCustomerPresenter {
    private final Service service;
    private final Scanner scanner;
    private final UpdateCustomerView updateCustomerView;

    public UpdateCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.updateCustomerView = new UpdateCustomerView(scanner);
    }

    public void begin() {
        Optional<String> customerId = CustomerIdPrompt.readExistingCustomerId(service, scanner);
        if (customerId.isEmpty()) {
            updateCustomerView.displayMessage("Cancelled.");
            return;
        }
        Optional<Customer> existing = service.getCustomerById(customerId.get());
        if (existing.isEmpty()) {
            updateCustomerView.displayMessage("Customer not found.");
            return;
        }
        String newName = updateCustomerView.getNewName();
        String newAddress = updateCustomerView.getNewAddress();
        try {
            Customer newCustomerData = new Customer(
                    customerId.get(), newName, newAddress, existing.get().getAdditionalAttributes());
            if (service.updateCustomer(newCustomerData)) {
                updateCustomerView.displayMessage("Customer updated successfully.");
            } else {
                updateCustomerView.displayMessage("Customer could not be updated.");
            }
        } catch (IllegalArgumentException e) {
            updateCustomerView.displayMessage(e.getMessage());
        }
    }
}
