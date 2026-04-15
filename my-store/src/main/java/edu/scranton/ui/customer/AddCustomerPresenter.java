package edu.scranton.ui.customer;

import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.customer.views.AddCustomerView;

public class AddCustomerPresenter {
    private final Service service;
    private final AddCustomerView addCustomerView;

    public AddCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.addCustomerView = new AddCustomerView(scanner);
    }

    public void begin() {
        String name = addCustomerView.getName();
        String address = addCustomerView.getAddress();
        try {
            Customer customer = new Customer(name, address);
            if (service.addCustomer(customer)) {
                addCustomerView.displayMessage("Customer added successfully!");
            } else {
                addCustomerView.displayMessage("Customer could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addCustomerView.displayMessage(e.getMessage());
        }
    }
}
