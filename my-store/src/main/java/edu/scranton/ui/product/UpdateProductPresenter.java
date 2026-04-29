package edu.scranton.ui.product;

import java.util.Optional;
import java.util.Scanner;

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
        String productId = updateProductView.getProductId();
        if (PromptDialogs.isCancel(productId)) {
            updateProductView.displayMessage("Cancelled.");
            return;
        }
        if (productId.isBlank()) {
            updateProductView.displayMessage("Product ID cannot be blank.");
            return;
        }
        Optional<Product> existing = service.getProductById(productId);
        if (existing.isEmpty()) {
            updateProductView.displayMessage("Product with ID " + productId + " not found.");
            return;
        }
        String newName = updateProductView.getNewName();
        String newDescription = updateProductView.getNewDescription();
        double newPrice = updateProductView.getNewPrice();
        try {
            // Preserve additionalAttributes from existing product
            Product newProductData = new Product(productId, newName, newDescription, newPrice, existing.get().getAdditionalAttributes());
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
