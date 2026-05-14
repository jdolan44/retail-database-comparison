package edu.scranton.ui.customer;

import java.util.Scanner;
import java.util.Optional;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.views.UpdateCustomerView;

public class UpdateCustomerPresenter {
    private final Service service;
    private final UpdateCustomerView updateCustomerView;

    public UpdateCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.updateCustomerView = new UpdateCustomerView(scanner);
    }

    public void begin() {
        String customerId = updateCustomerView.getCustomerId();
        if (PromptDialogs.isCancel(customerId)) {
            updateCustomerView.displayMessage("Cancelled.");
            return;
        }
        if (customerId.isBlank()) {
            updateCustomerView.displayMessage("Customer ID cannot be blank.");
            return;
        }
        Optional<Customer> existing = service.getCustomerById(customerId);
        if (existing.isEmpty()) {
            updateCustomerView.displayMessage("Customer with ID " + customerId + " not found.");
            return;
        }
        String newName = updateCustomerView.getNewName();
        String newAddress = updateCustomerView.getNewAddress();
        try {
            // Preserve additionalAttributes from existing customer
            Customer newCustomerData = new Customer(customerId, newName, newAddress, existing.get().getAdditionalAttributes());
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
