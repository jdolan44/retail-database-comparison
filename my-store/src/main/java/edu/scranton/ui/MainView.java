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
        System.out.println("11: Add Purchase Order");
        System.out.println("12: View Purchase Order by ID");
        System.out.println("13: View All Purchase Orders");
        System.out.println("14: Update Purchase Order");
        System.out.println("15: Delete Purchase Order");
        System.out.println("16: Add Line Item");
        System.out.println("17: View Line Item");
        System.out.println("18: View All Line Items for Order");
        System.out.println("19: Update Line Item");
        System.out.println("20: Delete Line Item");
        System.out.println("21: Exit");
    }

    public int getUserChoice() {
        System.out.print("Please make a selection (1-21): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        return choice;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}