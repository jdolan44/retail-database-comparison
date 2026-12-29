package edu.scranton.ui.customer.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.ui.PromptDialogs;

public class UpdateCustomerView {
    private final Scanner scanner;

    public UpdateCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getCustomerSelection(List<Customer> customers) {
        System.out.println("\nSelect a customer to update:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getName() + " (" + customers.get(i).getId() + ")");
        }
        System.out.print("Enter number" + PromptDialogs.CANCEL_ID_HINT);
        String input = scanner.nextLine();
        if (PromptDialogs.isCancel(input)) {
            return -1;
        }
        try {
            int selection = Integer.parseInt(input);
            if (selection >= 1 && selection <= customers.size()) {
                return selection - 1;
            }
        } catch (NumberFormatException e) { }
        return -2;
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
