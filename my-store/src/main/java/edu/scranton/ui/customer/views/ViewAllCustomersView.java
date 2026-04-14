package edu.scranton.ui.customer.views;

import java.util.List;

import edu.scranton.entity.Customer;

public class ViewAllCustomersView {

    public ViewAllCustomersView() { }

    public void displayCustomers(List<Customer> customers) {
        System.out.println("All Customers:");
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
}
