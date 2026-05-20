package edu.scranton.ui.customer.views;

import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.menu.views.MenuInput;

public class ViewAllCustomersView {

    public void displayRows(List<Customer> customers) {
        MenuInput.printNumberedList(customers, EntityDisplay::customer);
    }
}
