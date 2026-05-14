package edu.scranton.ui;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.menu.AnalyticsMenuPresenter;
import edu.scranton.ui.menu.CustomerMenuPresenter;
import edu.scranton.ui.menu.LineItemMenuPresenter;
import edu.scranton.ui.menu.ProductMenuPresenter;
import edu.scranton.ui.menu.PurchaseOrderMenuPresenter;

public class MainPresenter {
    private final MainView mainView;
    private final Service service;
    private final Scanner scanner;

    private CustomerMenuPresenter customerMenuPresenter;
    private ProductMenuPresenter productMenuPresenter;
    private PurchaseOrderMenuPresenter purchaseOrderMenuPresenter;
    private LineItemMenuPresenter lineItemMenuPresenter;
    private AnalyticsMenuPresenter analyticsMenuPresenter;

    public MainPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.mainView = new MainView(scanner);
    }

    public void begin() {
        boolean terminate = false;
        while (!terminate) {
            mainView.displayMainMenu();
            int mainMenuChoice = mainView.readMainMenuChoice();
            switch (mainMenuChoice) {
                case 1 -> getCustomerMenuPresenter().begin();
                case 2 -> getProductMenuPresenter().begin();
                case 3 -> getPurchaseOrderMenuPresenter().begin();
                case 4 -> getLineItemMenuPresenter().begin();
                case 5 -> getAnalyticsMenuPresenter().begin();
                case 6 -> {
                    terminate = true;
                    mainView.displayMessage("Exiting the application.");
                }
            }
        }
    }

    private CustomerMenuPresenter getCustomerMenuPresenter() {
        if (customerMenuPresenter == null) {
            customerMenuPresenter = new CustomerMenuPresenter(service, scanner);
        }
        return customerMenuPresenter;
    }

    private ProductMenuPresenter getProductMenuPresenter() {
        if (productMenuPresenter == null) {
            productMenuPresenter = new ProductMenuPresenter(service, scanner);
        }
        return productMenuPresenter;
    }

    private PurchaseOrderMenuPresenter getPurchaseOrderMenuPresenter() {
        if (purchaseOrderMenuPresenter == null) {
            purchaseOrderMenuPresenter = new PurchaseOrderMenuPresenter(service, scanner);
        }
        return purchaseOrderMenuPresenter;
    }

    private LineItemMenuPresenter getLineItemMenuPresenter() {
        if (lineItemMenuPresenter == null) {
            lineItemMenuPresenter = new LineItemMenuPresenter(service, scanner);
        }
        return lineItemMenuPresenter;
    }

    private AnalyticsMenuPresenter getAnalyticsMenuPresenter() {
        if (analyticsMenuPresenter == null) {
            analyticsMenuPresenter = new AnalyticsMenuPresenter(service, scanner);
        }
        return analyticsMenuPresenter;
    }
}
