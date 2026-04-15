package edu.scranton.ui;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainView {
    private final Scanner scanner;

    public MainView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMainMenu() {
        System.out.println("--- Main Menu ---");
        System.out.println("1: Customers");
        System.out.println("2: Products");
        System.out.println("3: Purchase orders");
        System.out.println("4: Line items");
        System.out.println("5: Exit");
    }

    public int readMainMenuChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice (1-5): ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (choice >= 1 && choice <= 5) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter 1 through 5.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
