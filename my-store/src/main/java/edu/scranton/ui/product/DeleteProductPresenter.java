package edu.scranton.ui.product;

import java.util.Scanner;
import java.util.List;

import edu.scranton.entity.Product;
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
        PromptDialogs.section("Delete product");
        List<Product> products = service.getAllProducts();
        if (products == null || products.isEmpty()) {
            deleteProductView.displayMessage("(No products available.)");
            return;
        }
        int selection = deleteProductView.getProductSelection(products);
        if (selection == -1) {
            deleteProductView.displayMessage("Cancelled.");
            return;
        }
        if (selection == -2) {
            deleteProductView.displayMessage("Invalid selection.");
            return;
        }
        String productId = products.get(selection).getId();
        if (service.deleteProduct(productId)) {
            deleteProductView.displayMessage("Product deleted successfully!");
        } else {
            deleteProductView.displayMessage("Product could not be deleted.");
        }
    }
}
