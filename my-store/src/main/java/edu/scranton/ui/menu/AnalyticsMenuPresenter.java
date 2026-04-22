package edu.scranton.ui.menu;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.analytics.FrequentProductBuyersPresenter;
import edu.scranton.ui.analytics.TopPurchasedProductsPresenter;
import edu.scranton.ui.analytics.TopSpendingCustomersPresenter;
import edu.scranton.ui.menu.views.AnalyticsMenuView;

public class AnalyticsMenuPresenter {
    private final AnalyticsMenuView analyticsMenuView;
    private final Service service;
    private final Scanner scanner;

    private FrequentProductBuyersPresenter frequentProductBuyersPresenter;
    private TopPurchasedProductsPresenter topPurchasedProductsPresenter;
    private TopSpendingCustomersPresenter topSpendingCustomersPresenter;

    public AnalyticsMenuPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.analyticsMenuView = new AnalyticsMenuView(scanner);
    }

    public void begin() {
        while (true) {
            analyticsMenuView.displayMenu();
            int choice = analyticsMenuView.readMenuChoice();
            if (choice == 4) {
                return;
            }
            switch (choice) {
                case 1 -> getFrequentProductBuyersPresenter().begin();
                case 2 -> getTopPurchasedProductsPresenter().begin();
                case 3 -> getTopSpendingCustomersPresenter().begin();
            }
        }
    }

    private FrequentProductBuyersPresenter getFrequentProductBuyersPresenter() {
        if (frequentProductBuyersPresenter == null) {
            frequentProductBuyersPresenter = new FrequentProductBuyersPresenter(service, scanner);
        }
        return frequentProductBuyersPresenter;
    }

    private TopPurchasedProductsPresenter getTopPurchasedProductsPresenter() {
        if (topPurchasedProductsPresenter == null) {
            topPurchasedProductsPresenter = new TopPurchasedProductsPresenter(service, scanner);
        }
        return topPurchasedProductsPresenter;
    }

    private TopSpendingCustomersPresenter getTopSpendingCustomersPresenter() {
        if (topSpendingCustomersPresenter == null) {
            topSpendingCustomersPresenter = new TopSpendingCustomersPresenter(service, scanner);
        }
        return topSpendingCustomersPresenter;
    }
}
