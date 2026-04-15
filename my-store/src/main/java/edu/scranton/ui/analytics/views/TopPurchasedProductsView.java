package edu.scranton.ui.analytics.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Product;

public class TopPurchasedProductsView {
    private final Scanner scanner;

    public TopPurchasedProductsView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readTopN() {
        while (true) {
            try {
                System.out.print("How many products to show (e.g. 5): ");
                int value = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (value >= 1) {
                    return value;
                }
                System.out.println("Please enter a positive integer.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    public void displayProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products to show.");
            return;
        }
        System.out.println("Top purchased products:");
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
