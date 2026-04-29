package edu.scranton.ui.customer;

import java.util.Scanner;
import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.customer.views.ViewCustomerView;

public class ViewCustomerPresenter {
    private final Service service;
    private final ViewCustomerView viewCustomerView;

    public ViewCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewCustomerView = new ViewCustomerView(scanner);
    }

    public void begin() {
        PromptDialogs.section("View customer");
        List<Customer> customers = service.getAllCustomers();
        if (customers == null || customers.isEmpty()) {
            viewCustomerView.displayMessage("(No customers available.)");
            return;
        }
        int selection = viewCustomerView.getCustomerSelection(customers);
        if (selection == -1) {
            viewCustomerView.displayMessage("Cancelled.");
            return;
        }
        if (selection == -2) {
            viewCustomerView.displayMessage("Invalid selection.");
            return;
        }
        viewCustomerView.displayCustomer(customers.get(selection));
    }
}
