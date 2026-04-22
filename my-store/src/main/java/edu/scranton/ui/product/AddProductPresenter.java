package edu.scranton.ui.product;

import java.util.Scanner;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.product.views.AddProductView;

public class AddProductPresenter {
    private final Service service;
    private final AddProductView addProductView;

    public AddProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.addProductView = new AddProductView(scanner);
    }

    public void begin() {
        String name = addProductView.getName();
        String description = addProductView.getDescription();
        double price = addProductView.getPrice();
        try {
            Product product = new Product(name, description, price);
            if (service.addProduct(product)) {
                addProductView.displayMessage("Product added successfully!");
            } else {
                addProductView.displayMessage("Product could not be saved.");
            }
        } catch (IllegalArgumentException e) {
            addProductView.displayMessage(e.getMessage());
        }
    }
}
