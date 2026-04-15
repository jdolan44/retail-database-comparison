package edu.scranton.ui.analytics.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.transfer.CustomerSpending;

public class TopSpendingCustomersView {
    private final Scanner scanner;

    public TopSpendingCustomersView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readTopN() {
        while (true) {
            try {
                System.out.print("How many customers to show (e.g. 5): ");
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

    public void displayCustomers(List<CustomerSpending> customers) {
        if (customers.isEmpty()) {
            System.out.println("No customers to show.");
            return;
        }
        System.out.println("Top spending customers:");
        for (CustomerSpending cs : customers) {
            System.out.println(cs.customer() + " " + cs.spending());
        }
    }
}
