package edu.scranton.ui.analytics.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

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

    public void displayRows(List<CustomerSpending> customers) {
        for (CustomerSpending cs : customers) {
            System.out.println(cs.customer().getName() + " [" + cs.customer().getId()
                    + "] - total spend across orders: " + String.format("%.2f", cs.spending()));
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
