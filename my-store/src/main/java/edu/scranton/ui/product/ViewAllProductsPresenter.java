package edu.scranton.ui.product;

import java.util.List;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.product.views.ViewAllProductsView;

public class ViewAllProductsPresenter {
    private final Service service;
    private final ViewAllProductsView viewAllProductsView;

    public ViewAllProductsPresenter(Service service) {
        this.service = service;
        this.viewAllProductsView = new ViewAllProductsView();
    }

    public void begin() {
        List<Product> products = service.getAllProducts();
        viewAllProductsView.displayProducts(products);
    }
}
