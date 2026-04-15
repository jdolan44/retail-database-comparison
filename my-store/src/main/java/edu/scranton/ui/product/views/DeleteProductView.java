package edu.scranton.ui.product.views;

import java.util.Scanner;

public class DeleteProductView {
    private final Scanner scanner;

    public DeleteProductView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getProductId() {
        System.out.print("Enter the ID of the product to delete: ");
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
