package edu.scranton.ui.menu.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class ProductMenuView {
    private final Scanner scanner;

    public ProductMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        PromptDialogs.section("Product operations");
        System.out.println("1: Add product");
        System.out.println("2: View product (pick from numbered list)");
        System.out.println("3: View all products");
        System.out.println("4: Update product (pick from numbered list)");
        System.out.println("5: Delete product (pick from numbered list)");
        System.out.println("6: Back to main menu");
    }

    public int readMenuChoice() {
        return MenuInput.readIntInRange(scanner, "Enter your choice (1-6): ", 1, 6);
    }
}
