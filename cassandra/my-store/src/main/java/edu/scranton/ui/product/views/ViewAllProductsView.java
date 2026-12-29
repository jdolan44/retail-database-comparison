package edu.scranton.ui.product.views;

import java.util.List;

import edu.scranton.entity.Product;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.menu.views.MenuInput;

public class ViewAllProductsView {

    public void displayRows(List<Product> products) {
        MenuInput.printNumberedList(products, EntityDisplay::product);
    }
}
