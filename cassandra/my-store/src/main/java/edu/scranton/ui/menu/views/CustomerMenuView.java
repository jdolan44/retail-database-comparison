package edu.scranton.ui.menu.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class CustomerMenuView {
    private final Scanner scanner;

    public CustomerMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        PromptDialogs.section("Customer operations");
        System.out.println("1: Add customer");
        System.out.println("2: View customer (pick from numbered list)");
        System.out.println("3: View all customers");
        System.out.println("4: Update customer (pick from numbered list)");
        System.out.println("5: Delete customer (pick from numbered list)");
        System.out.println("6: Back to main menu");
    }

    public int readMenuChoice() {
        return MenuInput.readIntInRange(scanner, "Enter your choice (1-6): ", 1, 6);
    }
}
