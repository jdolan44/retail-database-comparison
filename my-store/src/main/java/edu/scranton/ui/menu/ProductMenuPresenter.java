package edu.scranton.ui.menu;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.menu.views.ProductMenuView;
import edu.scranton.ui.product.AddProductPresenter;
import edu.scranton.ui.product.DeleteProductPresenter;
import edu.scranton.ui.product.UpdateProductPresenter;
import edu.scranton.ui.product.ViewAllProductsPresenter;
import edu.scranton.ui.product.ViewProductPresenter;

public class ProductMenuPresenter {
    private final ProductMenuView productMenuView;
    private final Service service;
    private final Scanner scanner;

    private AddProductPresenter addProductPresenter;
    private ViewProductPresenter viewProductPresenter;
    private ViewAllProductsPresenter viewAllProductsPresenter;
    private UpdateProductPresenter updateProductPresenter;
    private DeleteProductPresenter deleteProductPresenter;

    public ProductMenuPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.productMenuView = new ProductMenuView(scanner);
    }

    public void begin() {
        while (true) {
            productMenuView.displayMenu();
            int choice = productMenuView.readMenuChoice();
            if (choice == 6) {
                return;
            }
            switch (choice) {
                case 1 -> getAddProductPresenter().begin();
                case 2 -> getViewProductPresenter().begin();
                case 3 -> getViewAllProductsPresenter().begin();
                case 4 -> getUpdateProductPresenter().begin();
                case 5 -> getDeleteProductPresenter().begin();
            }
        }
    }

    private AddProductPresenter getAddProductPresenter() {
        if (addProductPresenter == null) {
            addProductPresenter = new AddProductPresenter(service, scanner);
        }
        return addProductPresenter;
    }

    private ViewProductPresenter getViewProductPresenter() {
        if (viewProductPresenter == null) {
            viewProductPresenter = new ViewProductPresenter(service, scanner);
        }
        return viewProductPresenter;
    }

    private ViewAllProductsPresenter getViewAllProductsPresenter() {
        if (viewAllProductsPresenter == null) {
            viewAllProductsPresenter = new ViewAllProductsPresenter(service);
        }
        return viewAllProductsPresenter;
    }

    private UpdateProductPresenter getUpdateProductPresenter() {
        if (updateProductPresenter == null) {
            updateProductPresenter = new UpdateProductPresenter(service, scanner);
        }
        return updateProductPresenter;
    }

    private DeleteProductPresenter getDeleteProductPresenter() {
        if (deleteProductPresenter == null) {
            deleteProductPresenter = new DeleteProductPresenter(service, scanner);
        }
        return deleteProductPresenter;
    }
}
