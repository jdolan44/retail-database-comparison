package edu.scranton.ui.product.views;

import java.util.List;

import edu.scranton.entity.Product;

public class ViewAllProductsView {

    public void displayRows(List<Product> products) {
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
