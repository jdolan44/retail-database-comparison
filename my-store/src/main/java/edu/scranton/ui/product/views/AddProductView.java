package edu.scranton.ui.product.views;

import java.util.Scanner;

public class AddProductView {
    private final Scanner scanner;

    public AddProductView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getName() {
        System.out.print("Enter product name: ");
        return scanner.nextLine();
    }

    public String getDescription() {
        System.out.print("Enter product description: ");
        return scanner.nextLine();
    }

    public double getPrice() {
        System.out.print("Enter product price: ");
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid price: ");
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
