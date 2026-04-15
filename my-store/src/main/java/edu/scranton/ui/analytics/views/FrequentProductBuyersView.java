package edu.scranton.ui.analytics.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Customer;

public class FrequentProductBuyersView {
    private final Scanner scanner;

    public FrequentProductBuyersView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readProductId() {
        System.out.print("Enter product ID: ");
        return scanner.nextLine().trim();
    }

    public int readMinDistinctOrders() {
        while (true) {
            try {
                System.out.print("Enter minimum number of distinct purchase orders (e.g. 5): ");
                int value = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (value >= 1) {
                    return value;
                }
                System.out.println("Please enter a positive integer.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    public void displayCustomers(List<Customer> customers) {
        if (customers.isEmpty()) {
            System.out.println("No customers matched.");
            return;
        }
        System.out.println("Matching customers:");
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
}
