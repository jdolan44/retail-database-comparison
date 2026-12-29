package edu.scranton.ui.customer;

import java.util.Scanner;
import java.util.List;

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
        PromptDialogs.section("Update customer");
        List<Customer> customers = service.getAllCustomers();
        if (customers == null || customers.isEmpty()) {
            updateCustomerView.displayMessage("(No customers available.)");
            return;
        }
        int selection = updateCustomerView.getCustomerSelection(customers);
        if (selection == -1) {
            updateCustomerView.displayMessage("Cancelled.");
            return;
        }
        if (selection == -2) {
            updateCustomerView.displayMessage("Invalid selection.");
            return;
        }
        String customerId = customers.get(selection).getId();
        String newName = updateCustomerView.getNewName();
        String newAddress = updateCustomerView.getNewAddress();
        try {
            // Preserve additionalAttributes from existing customer
            Customer newCustomerData = new Customer(customerId, newName, newAddress, customers.get(selection).getAdditionalAttributes());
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
