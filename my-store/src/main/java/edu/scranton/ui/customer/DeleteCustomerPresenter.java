package edu.scranton.ui.customer;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.customer.views.DeleteCustomerView;

public class DeleteCustomerPresenter {
    private final Service service;
    private final Scanner scanner;
    private final DeleteCustomerView deleteCustomerView;

    public DeleteCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.deleteCustomerView = new DeleteCustomerView();
    }

    public void begin() {
        Optional<String> customerId = CustomerIdPrompt.readExistingCustomerId(service, scanner);
        if (customerId.isEmpty()) {
            deleteCustomerView.displayMessage("Cancelled.");
            return;
        }
        if (service.deleteCustomer(customerId.get())) {
            deleteCustomerView.displayMessage("Customer deleted successfully!");
        } else {
            deleteCustomerView.displayMessage("Customer could not be deleted.");
        }
    }
}
