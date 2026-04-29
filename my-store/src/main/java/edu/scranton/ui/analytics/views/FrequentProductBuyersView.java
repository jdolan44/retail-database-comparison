package edu.scranton.ui.analytics.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import edu.scranton.transfer.CustomerProductOrderCount;

public class FrequentProductBuyersView {
    private final Scanner scanner;

    public FrequentProductBuyersView(Scanner scanner) {
        this.scanner = scanner;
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

    public void displayRows(List<CustomerProductOrderCount> rows) {
        for (CustomerProductOrderCount row : rows) {
            System.out.println(row.customer().getName() + " [" + row.customer().getId()
                    + "] - distinct orders including this product: " + row.productOrderCount());
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
