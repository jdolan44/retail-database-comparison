package edu.scranton.ui.product;

import java.util.Scanner;

import edu.scranton.service.Service;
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
        service.deleteProduct(productId);
        deleteProductView.displayMessage("Product deleted successfully!");
    }
}