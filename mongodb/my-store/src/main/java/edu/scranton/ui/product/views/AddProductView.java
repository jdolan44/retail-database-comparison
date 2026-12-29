package edu.scranton.ui.product.views;

import java.util.LinkedHashMap;
import java.util.Map;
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

    public Map<String, String> getAdditionalAttributes() {
        Map<String, String> additionalAttributes = new LinkedHashMap<>();
        System.out.println("Enter additional product attributes as key=value. Leave key blank to finish.");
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
