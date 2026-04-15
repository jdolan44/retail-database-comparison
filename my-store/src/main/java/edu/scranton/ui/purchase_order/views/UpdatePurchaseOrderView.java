package edu.scranton.ui.purchase_order.views;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class UpdatePurchaseOrderView {
    private final Scanner scanner;

    public UpdatePurchaseOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter the ID of the purchase order to update" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public LocalDateTime getNewOrderDate() {
        System.out.print("Enter the new order date and time (ISO-8601, e.g. 2024-03-15T14:30:00): ");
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
