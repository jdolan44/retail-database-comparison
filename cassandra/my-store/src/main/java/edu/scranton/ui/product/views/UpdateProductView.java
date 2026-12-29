package edu.scranton.ui.product.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class UpdateProductView {
    private final Scanner scanner;

    public UpdateProductView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getProductId() {
        System.out.print("Enter the ID of the product to update" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public String getNewName() {
        System.out.print("Enter the new name for the product: ");
        return scanner.nextLine();
    }

    public String getNewDescription() {
        System.out.print("Enter the new description for the product: ");
        return scanner.nextLine();
    }

    public double getNewPrice() {
        System.out.print("Enter the new price for the product: ");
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
