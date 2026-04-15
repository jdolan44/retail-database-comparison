package edu.scranton.ui;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.customer.AddCustomerPresenter;
import edu.scranton.ui.customer.DeleteCustomerPresenter;
import edu.scranton.ui.customer.UpdateCustomerPresenter;
import edu.scranton.ui.customer.ViewAllCustomersPresenter;
import edu.scranton.ui.customer.ViewCustomerPresenter;
import edu.scranton.ui.line_item.AddLineItemPresenter;
import edu.scranton.ui.line_item.DeleteLineItemPresenter;
import edu.scranton.ui.line_item.UpdateLineItemPresenter;
import edu.scranton.ui.line_item.ViewLineItemPresenter;
import edu.scranton.ui.line_item.ViewLineItemsForOrderPresenter;
import edu.scranton.ui.product.AddProductPresenter;
import edu.scranton.ui.product.DeleteProductPresenter;
import edu.scranton.ui.product.UpdateProductPresenter;
import edu.scranton.ui.product.ViewAllProductsPresenter;
import edu.scranton.ui.product.ViewProductPresenter;
import edu.scranton.ui.purchase_order.AddPurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.DeletePurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.UpdatePurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.ViewAllPurchaseOrdersPresenter;
import edu.scranton.ui.purchase_order.ViewPurchaseOrderPresenter;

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
    private AddPurchaseOrderPresenter addPurchaseOrderPresenter;
    private ViewPurchaseOrderPresenter viewPurchaseOrderPresenter;
    private ViewAllPurchaseOrdersPresenter viewAllPurchaseOrdersPresenter;
    private UpdatePurchaseOrderPresenter updatePurchaseOrderPresenter;
    private DeletePurchaseOrderPresenter deletePurchaseOrderPresenter;
    private AddLineItemPresenter addLineItemPresenter;
    private ViewLineItemPresenter viewLineItemPresenter;
    private ViewLineItemsForOrderPresenter viewLineItemsForOrderPresenter;
    private UpdateLineItemPresenter updateLineItemPresenter;
    private DeleteLineItemPresenter deleteLineItemPresenter;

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
                    getAddPurchaseOrderPresenter().begin();
                }
                case 12 -> {
                    getViewPurchaseOrderPresenter().begin();
                }
                case 13 -> {
                    getViewAllPurchaseOrdersPresenter().begin();
                }
                case 14 -> {
                    getUpdatePurchaseOrderPresenter().begin();
                }
                case 15 -> {
                    getDeletePurchaseOrderPresenter().begin();
                }
                case 16 -> {
                    getAddLineItemPresenter().begin();
                }
                case 17 -> {
                    getViewLineItemPresenter().begin();
                }
                case 18 -> {
                    getViewLineItemsForOrderPresenter().begin();
                }
                case 19 -> {
                    getUpdateLineItemPresenter().begin();
                }
                case 20 -> {
                    getDeleteLineItemPresenter().begin();
                }
                case 21 -> {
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
                if (choice >= 1 && choice <= 21) {
                    break;
                } else {
                    mainView.displayMessage("Invalid input! Please enter a number between 1 and 21.");
                }
            } catch (Exception e) {
                mainView.displayMessage("Invalid input! Please enter a number between 1 and 21.");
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

    private AddPurchaseOrderPresenter getAddPurchaseOrderPresenter() {
        if (addPurchaseOrderPresenter == null) {
            addPurchaseOrderPresenter = new AddPurchaseOrderPresenter(service, scanner);
        }
        return addPurchaseOrderPresenter;
    }

    private ViewPurchaseOrderPresenter getViewPurchaseOrderPresenter() {
        if (viewPurchaseOrderPresenter == null) {
            viewPurchaseOrderPresenter = new ViewPurchaseOrderPresenter(service, scanner);
        }
        return viewPurchaseOrderPresenter;
    }

    private ViewAllPurchaseOrdersPresenter getViewAllPurchaseOrdersPresenter() {
        if (viewAllPurchaseOrdersPresenter == null) {
            viewAllPurchaseOrdersPresenter = new ViewAllPurchaseOrdersPresenter(service);
        }
        return viewAllPurchaseOrdersPresenter;
    }

    private UpdatePurchaseOrderPresenter getUpdatePurchaseOrderPresenter() {
        if (updatePurchaseOrderPresenter == null) {
            updatePurchaseOrderPresenter = new UpdatePurchaseOrderPresenter(service, scanner);
        }
        return updatePurchaseOrderPresenter;
    }

    private DeletePurchaseOrderPresenter getDeletePurchaseOrderPresenter() {
        if (deletePurchaseOrderPresenter == null) {
            deletePurchaseOrderPresenter = new DeletePurchaseOrderPresenter(service, scanner);
        }
        return deletePurchaseOrderPresenter;
    }

    private AddLineItemPresenter getAddLineItemPresenter() {
        if (addLineItemPresenter == null) {
            addLineItemPresenter = new AddLineItemPresenter(service, scanner);
        }
        return addLineItemPresenter;
    }

    private ViewLineItemPresenter getViewLineItemPresenter() {
        if (viewLineItemPresenter == null) {
            viewLineItemPresenter = new ViewLineItemPresenter(service, scanner);
        }
        return viewLineItemPresenter;
    }

    private ViewLineItemsForOrderPresenter getViewLineItemsForOrderPresenter() {
        if (viewLineItemsForOrderPresenter == null) {
            viewLineItemsForOrderPresenter = new ViewLineItemsForOrderPresenter(service, scanner);
        }
        return viewLineItemsForOrderPresenter;
    }

    private UpdateLineItemPresenter getUpdateLineItemPresenter() {
        if (updateLineItemPresenter == null) {
            updateLineItemPresenter = new UpdateLineItemPresenter(service, scanner);
        }
        return updateLineItemPresenter;
    }

    private DeleteLineItemPresenter getDeleteLineItemPresenter() {
        if (deleteLineItemPresenter == null) {
            deleteLineItemPresenter = new DeleteLineItemPresenter(service, scanner);
        }
        return deleteLineItemPresenter;
    }
}
