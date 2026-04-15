package edu.scranton.ui.product.views;

import java.util.List;

import edu.scranton.entity.Product;

public class ViewAllProductsView {
    
    public ViewAllProductsView() { }

    public void displayProducts(List<Product> products) {
        System.out.println("All Products:");
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
