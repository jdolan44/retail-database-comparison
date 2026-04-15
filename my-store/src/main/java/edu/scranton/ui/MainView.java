package edu.scranton.ui;

import java.util.Scanner;

public class MainView {
    private final Scanner scanner;

    public MainView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMainMenu() {
        System.out.println("--- Main Menu ---");
        System.out.println("1: Add Customer");
        System.out.println("2: View Customer by ID");
        System.out.println("3: View All Customers");
        System.out.println("4: Update Customer");
        System.out.println("5: Delete Customer");
        System.out.println("6: Add Product");
        System.out.println("7: View Product by ID");
        System.out.println("8: View All Products");
        System.out.println("9: Update Product");
        System.out.println("10: Delete Product");
        System.out.println("11: Exit");
    }

    public int getUserChoice() {
        System.out.print("Please make a selection (1-11): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        return choice;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}