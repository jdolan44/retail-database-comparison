package edu.scranton.ui.product.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class DeleteProductView {
    private final Scanner scanner;

    public DeleteProductView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getProductId() {
        System.out.print("Enter the ID of the product to delete" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
