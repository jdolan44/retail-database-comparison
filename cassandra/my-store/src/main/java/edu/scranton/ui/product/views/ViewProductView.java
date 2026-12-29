package edu.scranton.ui.product.views;

import edu.scranton.entity.Product;
import edu.scranton.ui.EntityDisplay;

public class ViewProductView {

    public void displayProduct(Product product) {
        System.out.println(EntityDisplay.product(product));
        System.out.println(product.getDescription());
        System.out.println("ID: " + product.getId());
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
