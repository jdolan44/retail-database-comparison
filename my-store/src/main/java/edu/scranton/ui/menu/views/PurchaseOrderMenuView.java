package edu.scranton.ui.menu.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class PurchaseOrderMenuView {
    private final Scanner scanner;

    public PurchaseOrderMenuView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        PromptDialogs.section("Purchase order operations");
        System.out.println("1: Add purchase order (pick customer; optional line items after)");
        System.out.println("2: View purchase order (pick from numbered list)");
        System.out.println("3: View all purchase orders");
        System.out.println("4: View purchase orders for a customer (pick customer, see receipt)");
        System.out.println("5: Update purchase order (pick from numbered list)");
        System.out.println("6: Delete purchase order (pick from numbered list)");
        System.out.println("7: Back to main menu");
    }

    public int readMenuChoice() {
        return MenuInput.readIntInRange(scanner, "Enter your choice (1-7): ", 1, 7);
    }
}
