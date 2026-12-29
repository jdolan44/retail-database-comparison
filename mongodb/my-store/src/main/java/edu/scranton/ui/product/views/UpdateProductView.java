package edu.scranton.ui.product.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Product;
import edu.scranton.ui.PromptDialogs;

public class UpdateProductView {
    private final Scanner scanner;

    public UpdateProductView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getProductSelection(List<Product> products) {
        System.out.println("\nSelect a product to update:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).getName() + " - $" + String.format("%.2f", products.get(i).getPrice()) + " (" + products.get(i).getId() + ")");
        }
        System.out.print("Enter number" + PromptDialogs.CANCEL_ID_HINT);
        String input = scanner.nextLine();
        if (PromptDialogs.isCancel(input)) {
            return -1;
        }
        try {
            int selection = Integer.parseInt(input);
            if (selection >= 1 && selection <= products.size()) {
                return selection - 1;
            }
        } catch (NumberFormatException e) {
            // Fall through
        }
        return -2; // Invalid selection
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
