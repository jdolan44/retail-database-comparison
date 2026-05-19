package edu.scranton.ui.product;

import java.util.Scanner;
import java.util.Optional;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.product.views.ViewProductView;

public class ViewProductPresenter {
    private final Service service;
    private final ViewProductView viewProductView;

    public ViewProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewProductView = new ViewProductView(scanner);
    }

    public void begin() {
        String productId = viewProductView.getProductId();
        if (PromptDialogs.isCancel(productId)) {
            viewProductView.displayMessage("Cancelled.");
            return;
        }
        if (productId.isBlank()) {
            viewProductView.displayMessage("Product ID cannot be blank.");
            return;
        }
        Optional<Product> product = service.getProductById(productId);
        if (product.isPresent()) {
            viewProductView.displayProduct(product.get());
        } else {
            viewProductView.displayMessage("Product with ID " + productId + " not found.");
        }
    }
}
