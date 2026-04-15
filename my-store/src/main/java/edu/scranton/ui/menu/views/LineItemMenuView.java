package edu.scranton.ui.menu.views;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LineItemMenuView {
    private final Scanner scanner;

    public LineItemMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        System.out.println("--- Line item operations ---");
        System.out.println("1: Add line item");
        System.out.println("2: View line item");
        System.out.println("3: View all line items for an order");
        System.out.println("4: Update line item");
        System.out.println("5: Delete line item");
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
