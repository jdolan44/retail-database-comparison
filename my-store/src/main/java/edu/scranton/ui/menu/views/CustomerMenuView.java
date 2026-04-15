package edu.scranton.ui.menu.views;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CustomerMenuView {
    private final Scanner scanner;

    public CustomerMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        System.out.println("--- Customer operations ---");
        System.out.println("1: Add customer");
        System.out.println("2: View customer by ID");
        System.out.println("3: View all customers");
        System.out.println("4: Update customer");
        System.out.println("5: Delete customer");
        System.out.println("6: Back to main menu");
    }

    public int readMenuChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice (1-6): ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (choice >= 1 && choice <= 6) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter 1 through 6.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }
}
