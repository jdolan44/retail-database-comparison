package edu.scranton.ui.purchase_order.views;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.menu.views.MenuInput;

public class AddPurchaseOrderView {
    private final Scanner scanner;

    public AddPurchaseOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public LocalDateTime getOrderDate() {
        System.out.print("Enter order date and time (e.g. 2024-03-15T14:30:00), or press Enter for now: ");
        while (true) {
            String line = scanner.nextLine();
            if (line.isBlank()) {
                return LocalDateTime.now();
            }
            try {
                return LocalDateTime.parse(line);
            } catch (DateTimeParseException e) {
                System.out.print("Invalid date/time. Use e.g. 2024-03-15T14:30:00 or press Enter for now: ");
            }
        }
    }

    public void displayRows(Service service, List<LineItem> lineItems) {
        MenuInput.printNumberedList(lineItems, lineItem -> EntityDisplay.lineItemSummary(service, lineItem));
    }

    public int readLineItemManagementChoice() {
        System.out.println("1: Add line item");
        System.out.println("2: Update line item quantity");
        System.out.println("3: Delete line item");
        System.out.println("4: Finished managing line items");
        return MenuInput.readIntInRange(scanner, "Choose an option (1-4): ", 1, 4);
    }

    public int getLineItemQuantity() {
        System.out.print("Enter quantity: ");
        while (true) {
            try {
                int parsedQuantity = Integer.parseInt(scanner.nextLine());
                if (parsedQuantity > 0) {
                    return parsedQuantity;
                }
                System.out.print("Quantity must be positive. Enter quantity: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a whole number for quantity: ");
            }
        }
    }

    public int getLineItemNewQuantity() {
        System.out.print("Enter the new quantity: ");
        while (true) {
            try {
                int parsedQuantity = Integer.parseInt(scanner.nextLine());
                if (parsedQuantity > 0) {
                    return parsedQuantity;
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
