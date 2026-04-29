package edu.scranton.ui.customer.views;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.ui.PromptDialogs;

public class ViewCustomerView {
    private final Scanner scanner;

    public ViewCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getCustomerSelection(List<Customer> customers) {
        System.out.println("\nSelect a customer:");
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

    public void displayCustomer(Customer customer) {
        System.out.println(customer);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
