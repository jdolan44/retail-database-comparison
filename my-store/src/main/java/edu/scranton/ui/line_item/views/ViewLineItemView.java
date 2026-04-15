package edu.scranton.ui.line_item.views;

import java.util.Scanner;

import edu.scranton.entity.LineItem;

public class ViewLineItemView {
    private final Scanner scanner;

    public ViewLineItemView(Scanner scanner) {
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
            } catch (NumberFormatException numberFormatException) {
                System.out.print("Invalid input. Enter a whole number for line number: ");
            }
        }
    }

    public void displayLineItem(LineItem lineItem) {
        System.out.println(lineItem);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
