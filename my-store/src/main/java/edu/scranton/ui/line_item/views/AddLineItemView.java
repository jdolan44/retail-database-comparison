package edu.scranton.ui.line_item.views;

import java.util.Scanner;

public class AddLineItemView {
    private final Scanner scanner;

    public AddLineItemView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter purchase order ID: ");
        return scanner.nextLine();
    }

    public String getProductId() {
        System.out.print("Enter product ID: ");
        return scanner.nextLine();
    }

    public int getQuantity() {
        System.out.print("Enter quantity: ");
        while (true) {
            try {
                int parsedQuantity = Integer.parseInt(scanner.nextLine());
                if (parsedQuantity > 0) {
                    return parsedQuantity;
                }
                System.out.print("Quantity must be positive. Enter quantity: ");
            } catch (NumberFormatException numberFormatException) {
                System.out.print("Invalid input. Enter a whole number for quantity: ");
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
