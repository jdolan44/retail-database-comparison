package edu.scranton.ui.product;

import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.ProductIdPrompt;
import edu.scranton.ui.product.views.ViewProductView;

public class ViewProductPresenter {
    private final Service service;
    private final Scanner scanner;
    private final ViewProductView viewProductView;

    public ViewProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.viewProductView = new ViewProductView();
    }

    public void begin() {
        Optional<String> productId = ProductIdPrompt.readExistingProductId(service, scanner);
        if (productId.isEmpty()) {
            viewProductView.displayMessage("Cancelled.");
            return;
        }
        Optional<Product> product = service.getProductById(productId.get());
        if (product.isPresent()) {
            viewProductView.displayProduct(product.get());
        } else {
            viewProductView.displayMessage("Product not found.");
        }
    }
}
