package edu.scranton.ui.customer.views;

import java.util.Scanner;

public class AddCustomerView {
    private final Scanner scanner;

    public AddCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getName() {
        System.out.print("Enter your name: ");
        return scanner.nextLine();
    }

    public String getAddress() {
        System.out.print("Enter your address: ");
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
