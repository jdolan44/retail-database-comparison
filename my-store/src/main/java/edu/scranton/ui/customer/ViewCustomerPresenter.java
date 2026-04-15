package edu.scranton.ui.customer;

import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.customer.views.ViewCustomerView;

public class ViewCustomerPresenter {
    private final Service service;
    private final ViewCustomerView viewCustomerView;

    public ViewCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewCustomerView = new ViewCustomerView(scanner);
    }

    public void begin() {
        String customerId = viewCustomerView.getCustomerId();
        Customer customer = service.getCustomerById(customerId);
        if (customer != null) {
            viewCustomerView.displayCustomer(customer);
        } else {
            viewCustomerView.displayMessage("Customer with ID " + customerId + " not found.");
        }
    }
}
