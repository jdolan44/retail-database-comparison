package edu.scranton.ui.customer.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class UpdateCustomerView {
    private final Scanner scanner;

    public UpdateCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getCustomerId() {
        System.out.print("Enter the ID of the customer to update" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public String getNewName() {
        System.out.print("Enter the new name for the customer: ");
        return scanner.nextLine();
    }

    public String getNewAddress() {
        System.out.print("Enter the new address for the customer: ");
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
