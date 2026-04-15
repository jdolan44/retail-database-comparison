package edu.scranton.ui.customer.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class DeleteCustomerView {
    private final Scanner scanner;

    public DeleteCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCustomerId() {
        System.out.print("Enter the ID of the customer to delete" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
