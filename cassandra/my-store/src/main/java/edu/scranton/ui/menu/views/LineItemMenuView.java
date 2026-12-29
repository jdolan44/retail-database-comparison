package edu.scranton.ui.menu.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class LineItemMenuView {
    private final Scanner scanner;

    public LineItemMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        PromptDialogs.section("Line item operations");
        System.out.println("1: Add line item (pick order and product from numbered lists)");
        System.out.println("2: View line item (pick order, then line from list)");
        System.out.println("3: View all line items for an order (pick order from list)");
        System.out.println("4: Update line item (pick order, then line from list)");
        System.out.println("5: Delete line item (pick order, then line from list)");
        System.out.println("6: Back to main menu");
    }

    public int readMenuChoice() {
        return MenuInput.readIntInRange(scanner, "Enter your choice (1-6): ", 1, 6);
    }
}
