package edu.scranton.ui.customer.views;

import java.util.List;

import edu.scranton.entity.Customer;

public class ViewAllCustomersView {

    public void displayRows(List<Customer> customers) {
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
}
