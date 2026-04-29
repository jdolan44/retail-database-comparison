package edu.scranton.ui.product;

import java.util.Scanner;
import java.util.List;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.product.views.UpdateProductView;

public class UpdateProductPresenter {
    private final Service service;
    private final UpdateProductView updateProductView;

    public UpdateProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.updateProductView = new UpdateProductView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Update product");
        List<Product> products = service.getAllProducts();
        if (products == null || products.isEmpty()) {
            updateProductView.displayMessage("(No products available.)");
            return;
        }
        int selection = updateProductView.getProductSelection(products);
        if (selection == -1) {
            updateProductView.displayMessage("Cancelled.");
            return;
        }
        if (selection == -2) {
            updateProductView.displayMessage("Invalid selection.");
            return;
        }
        String productId = products.get(selection).getId();
        String newName = updateProductView.getNewName();
        String newDescription = updateProductView.getNewDescription();
        double newPrice = updateProductView.getNewPrice();
        try {
            // Preserve additionalAttributes from existing product
            Product newProductData = new Product(productId, newName, newDescription, newPrice, products.get(selection).getAdditionalAttributes());
            if (service.updateProduct(newProductData)) {
                updateProductView.displayMessage("Product updated successfully.");
            } else {
                updateProductView.displayMessage("Product could not be updated.");
            }
        } catch (IllegalArgumentException e) {
            updateProductView.displayMessage(e.getMessage());
        }
    }
}
