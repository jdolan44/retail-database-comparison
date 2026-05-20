package edu.scranton.ui.product;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.ProductIdPrompt;
import edu.scranton.ui.product.views.UpdateProductView;

public class UpdateProductPresenter {
    private final Service service;
    private final Scanner scanner;
    private final UpdateProductView updateProductView;

    public UpdateProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.updateProductView = new UpdateProductView(scanner);
    }

    public void begin() {
        Optional<String> productId = ProductIdPrompt.readExistingProductId(service, scanner);
        if (productId.isEmpty()) {
            updateProductView.displayMessage("Cancelled.");
            return;
        }
        Optional<Product> existing = service.getProductById(productId.get());
        if (existing.isEmpty()) {
            updateProductView.displayMessage("Product not found.");
            return;
        }
        String newName = updateProductView.getNewName();
        String newDescription = updateProductView.getNewDescription();
        double newPrice = updateProductView.getNewPrice();
        try {
            Product newProductData = new Product(
                    productId.get(), newName, newDescription, newPrice, existing.get().getAdditionalAttributes());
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
