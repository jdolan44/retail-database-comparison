package edu.scranton.ui.customer.views;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AddCustomerView {
    private final Scanner scanner;

    public AddCustomerView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getName() {
        System.out.print("Enter your name: ");
        return scanner.nextLine();
    }

    public String getAddress() {
        System.out.print("Enter your address: ");
        return scanner.nextLine();
    }

    public Map<String, String> getAdditionalAttributes() {
        Map<String, String> additionalAttributes = new LinkedHashMap<>();
        System.out.println("Enter additional customer attributes as key=value. Leave key blank to finish.");
        while (true) {
            System.out.print("Key: ");
            String key = scanner.nextLine().trim();
            if (key.isEmpty()) {
                break;
            }
            System.out.print("Value: ");
            String value = scanner.nextLine();
            additionalAttributes.put(key, value);
        }
        return additionalAttributes;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
