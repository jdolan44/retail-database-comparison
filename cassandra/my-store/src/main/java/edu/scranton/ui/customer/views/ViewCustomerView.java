package edu.scranton.ui.customer.views;

import edu.scranton.entity.Customer;
import edu.scranton.ui.EntityDisplay;

public class ViewCustomerView {

    public void displayCustomer(Customer customer) {
        System.out.println(EntityDisplay.customer(customer));
        System.out.println("ID: " + customer.getId());
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
