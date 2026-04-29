package edu.scranton.ui.customer;

import java.util.Map;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.transfer.NewCustomerData;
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
        Map<String, String> additionalAttributes = addCustomerView.getAdditionalAttributes();
        try {
            NewCustomerData newCustomerData = new NewCustomerData(name, address, additionalAttributes);
            if (service.addCustomer(newCustomerData).isPresent()) {
                addCustomerView.displayMessage("Customer added successfully!");
            } else {
                addCustomerView.displayMessage("Customer could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addCustomerView.displayMessage(e.getMessage());
        }
    }
}
