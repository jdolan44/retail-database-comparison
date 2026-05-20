package edu.scranton.ui.product;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.line_item.ProductIdPrompt;
import edu.scranton.ui.product.views.DeleteProductView;

public class DeleteProductPresenter {
    private final Service service;
    private final Scanner scanner;
    private final DeleteProductView deleteProductView;

    public DeleteProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.deleteProductView = new DeleteProductView();
    }

    public void begin() {
        Optional<String> productId = ProductIdPrompt.readExistingProductId(service, scanner);
        if (productId.isEmpty()) {
            deleteProductView.displayMessage("Cancelled.");
            return;
        }
        if (service.deleteProduct(productId.get())) {
            deleteProductView.displayMessage("Product deleted successfully!");
        } else {
            deleteProductView.displayMessage("Product could not be deleted.");
        }
    }
}
