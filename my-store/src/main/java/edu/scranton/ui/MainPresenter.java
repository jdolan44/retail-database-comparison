package edu.scranton.ui;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.customer.AddCustomerPresenter;
import edu.scranton.ui.customer.ViewCustomerPresenter;
import edu.scranton.ui.customer.ViewAllCustomersPresenter;
import edu.scranton.ui.customer.UpdateCustomerPresenter;
import edu.scranton.ui.customer.DeleteCustomerPresenter;
import edu.scranton.ui.product.*;

public class MainPresenter {
    private final MainView mainView;
    private final Service service;
    private final Scanner scanner;

    private AddCustomerPresenter addCustomerPresenter;
    private ViewCustomerPresenter viewCustomerPresenter;
    private ViewAllCustomersPresenter viewAllCustomersPresenter;
    private UpdateCustomerPresenter updateCustomerPresenter;
    private DeleteCustomerPresenter deleteCustomerPresenter;
    private AddProductPresenter addProductPresenter;
    private ViewProductPresenter viewProductPresenter;
    private ViewAllProductsPresenter viewAllProductsPresenter;
    private UpdateProductPresenter updateProductPresenter;
    private DeleteProductPresenter deleteProductPresenter;

    public MainPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.mainView = new MainView(scanner);
    }

    public void begin() {
        boolean terminate = false;

        String welcomeMessage = "";
        mainView.displayMessage(welcomeMessage);

        while (!terminate) {
            mainView.displayMainMenu();
            int choice = getValidUserChoice();

            switch (choice) {
                case 1 ->
                    getAddCustomerPresenter().begin();
                case 2 -> {
                    getViewCustomerPresenter().begin();
                }
                case 3 -> {
                    getViewAllCustomersPresenter().begin();
                }
                case 4 -> {
                    getUpdateCustomerPresenter().begin();
                }
                case 5 -> {
                    getDeleteCustomerPresenter().begin();
                }
                case 6 -> {
                    getAddProductPresenter().begin();
                }
                case 7 -> {
                    getViewProductPresenter().begin();
                }
                case 8 -> {
                    getViewAllProductsPresenter().begin();
                }
                case 9 -> {
                    getUpdateProductPresenter().begin();
                }
                case 10 -> {
                    getDeleteProductPresenter().begin();
                }
                case 11 -> {
                    terminate = true;
                    mainView.displayMessage("Exiting the application.");
                }
                default -> mainView.displayMessage("Invalid choice, please try again.");
            }
        }
    }

     private int getValidUserChoice() {
        int choice;
        while (true) {
            try {
                choice = mainView.getUserChoice();
                if (choice >= 1 && choice <= 11) {
                    break;
                } else {
                    mainView.displayMessage("Invalid input! Please enter a number between 1 and 6.");
                }
            } catch (Exception e) {
                mainView.displayMessage("Invalid input! Please enter a number between 1 and 6.");
                scanner.nextLine(); 
            }
        }
        return choice;
    }

    // Lazy load the presenters
    private AddCustomerPresenter getAddCustomerPresenter() {
        if (addCustomerPresenter == null) {
            addCustomerPresenter = new AddCustomerPresenter(service, scanner);
        }
        return addCustomerPresenter;
    }

    private ViewCustomerPresenter getViewCustomerPresenter() {
        if (viewCustomerPresenter == null) {
            viewCustomerPresenter = new ViewCustomerPresenter(service, scanner);
        }
        return viewCustomerPresenter;
    }

    private ViewAllCustomersPresenter getViewAllCustomersPresenter() {
        if (viewAllCustomersPresenter == null) {
            viewAllCustomersPresenter = new ViewAllCustomersPresenter(service);
        }
        return viewAllCustomersPresenter;
    }

    private UpdateCustomerPresenter getUpdateCustomerPresenter() {
        if (updateCustomerPresenter == null) {
            updateCustomerPresenter = new UpdateCustomerPresenter(service, scanner);
        }
        return updateCustomerPresenter;
    }

    private DeleteCustomerPresenter getDeleteCustomerPresenter() {
        if (deleteCustomerPresenter == null) {
            deleteCustomerPresenter = new DeleteCustomerPresenter(service, scanner);
        }
        return deleteCustomerPresenter;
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
