package edu.scranton.ui.product.views;

import java.util.Scanner;

import edu.scranton.entity.Product;

public class ViewProductView {
    private final Scanner scanner;

    public ViewProductView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getProductId() {
        System.out.print("Enter the ID of the product you want to view: ");
        return scanner.nextLine();
    }

    public void displayProduct(Product product) {
        System.out.println(product);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
