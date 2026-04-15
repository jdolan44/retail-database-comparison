package edu.scranton.ui.purchase_order.views;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AddPurchaseOrderView {
    private final Scanner scanner;

    public AddPurchaseOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCustomerId() {
        System.out.print("Enter customer ID for this order: ");
        return scanner.nextLine();
    }

    public LocalDateTime getOrderDate() {
        System.out.print("Enter order date and time (ISO-8601, e.g. 2024-03-15T14:30:00): ");
        while (true) {
            try {
                return LocalDateTime.parse(scanner.nextLine());
            } catch (DateTimeParseException e) {
                System.out.print("Invalid date/time. Please use ISO-8601 format: ");
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
