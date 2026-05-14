package edu.scranton.ui.product;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.product.views.DeleteProductView;

public class DeleteProductPresenter {
    private final Service service;
    private final DeleteProductView deleteProductView;

    public DeleteProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.deleteProductView = new DeleteProductView(scanner);
    }

    public void begin() {
        String productId = deleteProductView.getProductId();
        if (PromptDialogs.isCancel(productId)) {
            deleteProductView.displayMessage("Cancelled.");
            return;
        }
        if (productId.isBlank()) {
            deleteProductView.displayMessage("Product ID cannot be blank.");
            return;
        }
        if (service.getProductById(productId).isEmpty()) {
            deleteProductView.displayMessage("Product with ID " + productId + " not found.");
            return;
        }
        if (service.deleteProduct(productId)) {
            deleteProductView.displayMessage("Product deleted successfully!");
        } else {
            deleteProductView.displayMessage("Product could not be deleted.");
        }
    }
}
