package edu.scranton.ui.customer;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.views.DeleteCustomerView;

public class DeleteCustomerPresenter {
    private final Service service;
    private final DeleteCustomerView deleteCustomerView;

    public DeleteCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.deleteCustomerView = new DeleteCustomerView(scanner);
    }

    public void begin() {
        String customerId = deleteCustomerView.getCustomerId();
        if (PromptDialogs.isCancel(customerId)) {
            deleteCustomerView.displayMessage("Cancelled.");
            return;
        }
        if (customerId.isBlank()) {
            deleteCustomerView.displayMessage("Customer ID cannot be blank.");
            return;
        }
        if (service.getCustomerById(customerId).isEmpty()) {
            deleteCustomerView.displayMessage("Customer with ID " + customerId + " not found.");
            return;
        }
        if (service.deleteCustomer(customerId)) {
            deleteCustomerView.displayMessage("Customer deleted successfully!");
        } else {
            deleteCustomerView.displayMessage("Customer could not be deleted.");
        }
    }
}
