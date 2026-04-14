package edu.scranton.ui.customer;

import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;

public class AddCustomerPresenter {
    private Service service;
    private AddCustomerView addCustomerView;

    public AddCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.addCustomerView = new AddCustomerView(scanner);
    }

    public void begin() {
        String name = addCustomerView.getName();
        String address = addCustomerView.getAddress();
        Customer customer = new Customer(name, address);
        service.addCustomer(customer);
        addCustomerView.displayMessage("Customer added successfully!");
    }
}
