package edu.scranton.ui.menu.views;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PurchaseOrderMenuView {
    private final Scanner scanner;

    public PurchaseOrderMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        System.out.println("--- Purchase order operations ---");
        System.out.println("1: Add purchase order");
        System.out.println("2: View purchase order by ID");
        System.out.println("3: View all purchase orders");
        System.out.println("4: View purchase orders for a customer");
        System.out.println("5: Update purchase order");
        System.out.println("6: Delete purchase order");
        System.out.println("7: Back to main menu");
    }

    public int readMenuChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice (1-7): ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (choice >= 1 && choice <= 7) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter 1 through 7.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }
}
