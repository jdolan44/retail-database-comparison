package edu.scranton.ui.menu.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class AnalyticsMenuView {
    private final Scanner scanner;

    public AnalyticsMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        PromptDialogs.section("Analytics");
        System.out.println("1: Customers with at least N orders for a product (pick product from list)");
        System.out.println("2: Top purchased products");
        System.out.println("3: Top spending customers");
        System.out.println("4: Back to main menu");
    }

    public int readMenuChoice() {
        return MenuInput.readIntInRange(scanner, "Enter your choice (1-4): ", 1, 4);
    }
}
