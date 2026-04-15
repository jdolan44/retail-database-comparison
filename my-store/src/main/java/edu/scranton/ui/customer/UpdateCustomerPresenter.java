package edu.scranton.ui.customer;

import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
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
        String newName = updateCustomerView.getNewName();
        String newAddress = updateCustomerView.getNewAddress();
        Customer newCustomerData = new Customer(customerId, newName, newAddress);

        service.updateCustomer(newCustomerData);
        updateCustomerView.displayMessage("Customer updated successfully.");
    }
}
