package edu.scranton.ui.product;

import java.util.Scanner;
import java.util.List;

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
        PromptDialogs.section("View product");
        List<Product> products = service.getAllProducts();
        if (products == null || products.isEmpty()) {
            viewProductView.displayMessage("(No products available.)");
            return;
        }
        int selection = viewProductView.getProductSelection(products);
        if (selection == -1) {
            viewProductView.displayMessage("Cancelled.");
            return;
        }
        if (selection == -2) {
            viewProductView.displayMessage("Invalid selection.");
            return;
        }
        viewProductView.displayProduct(products.get(selection));
    }
}
