package edu.scranton.ui.line_item.views;

import java.util.Scanner;

public class UpdateLineItemView {
    private final Scanner scanner;

    public UpdateLineItemView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter purchase order ID: ");
        return scanner.nextLine();
    }

    public int getLineNumber() {
        System.out.print("Enter line number: ");
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a whole number for line number: ");
            }
        }
    }

    public int getNewQuantity() {
        System.out.print("Enter the new quantity: ");
        while (true) {
            try {
                int q = Integer.parseInt(scanner.nextLine());
                if (q > 0) {
                    return q;
                }
                System.out.print("Quantity must be positive. Enter new quantity: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a whole number for quantity: ");
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
