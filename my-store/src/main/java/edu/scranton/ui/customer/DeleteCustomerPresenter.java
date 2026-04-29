package edu.scranton.ui.customer;

import java.util.Scanner;
import java.util.List;

import edu.scranton.entity.Customer;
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
        PromptDialogs.section("Delete customer");
        List<Customer> customers = service.getAllCustomers();
        if (customers == null || customers.isEmpty()) {
            deleteCustomerView.displayMessage("(No customers available.)");
            return;
        }
        int selection = deleteCustomerView.getCustomerSelection(customers);
        if (selection == -1) {
            deleteCustomerView.displayMessage("Cancelled.");
            return;
        }
        if (selection == -2) {
            deleteCustomerView.displayMessage("Invalid selection.");
            return;
        }
        String customerId = customers.get(selection).getId();
        if (service.deleteCustomer(customerId)) {
            deleteCustomerView.displayMessage("Customer deleted successfully!");
        } else {
            deleteCustomerView.displayMessage("Customer could not be deleted.");
        }
    }
}
