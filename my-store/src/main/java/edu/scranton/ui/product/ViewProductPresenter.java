package edu.scranton.ui.product;

import java.util.Scanner;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.product.views.ViewProductView;

public class ViewProductPresenter {
    Service service;
    private ViewProductView viewProductView;

    public ViewProductPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewProductView = new ViewProductView(scanner);
    }

    public void begin() {
        String productId = viewProductView.getProductId();
        Product product = service.getProductById(productId);
        if (product != null) {
            viewProductView.displayProduct(product);
        } else {
            viewProductView.displayMessage("Product with ID " + productId + " not found.");
        }
    }
}
