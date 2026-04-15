package edu.scranton.ui.customer.views;

import java.util.Scanner;

import edu.scranton.entity.Customer;

public class ViewCustomerView {
    private final Scanner scanner;

    public ViewCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCustomerId() {
        System.out.print("Enter the ID of the customer you want to view: ");
        return scanner.nextLine();
    }

    public void displayCustomer(Customer customer) {
        System.out.println(customer);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
