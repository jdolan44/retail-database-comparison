package edu.scranton.ui.menu.views;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AnalyticsMenuView {
    private final Scanner scanner;

    public AnalyticsMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        System.out.println("--- Analytics ---");
        System.out.println("1: Customers with at least N distinct orders containing a product");
        System.out.println("2: Top purchased products");
        System.out.println("3: Top spending customers");
        System.out.println("4: Back to main menu");
    }

    public int readMenuChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice (1-4): ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter 1 through 4.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }
}
