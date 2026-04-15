package edu.scranton.ui.customer;

import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.ui.customer.views.ViewAllCustomersView;

public class ViewAllCustomersPresenter {
    private final Service service;
    private final ViewAllCustomersView viewAllCustomersView;

    public ViewAllCustomersPresenter(Service service) {
        this.service = service;
        this.viewAllCustomersView = new ViewAllCustomersView();
    }

    public void begin() {
        List<Customer> customers = service.getAllCustomers();
        viewAllCustomersView.displayCustomers(customers);
    }
}
