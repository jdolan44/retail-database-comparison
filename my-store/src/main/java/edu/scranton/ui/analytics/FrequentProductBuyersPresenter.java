package edu.scranton.ui.analytics;

import java.util.List;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.ui.analytics.views.FrequentProductBuyersView;

public class FrequentProductBuyersPresenter {
    private final Service service;
    private final FrequentProductBuyersView view;

    public FrequentProductBuyersPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.view = new FrequentProductBuyersView(scanner);
    }

    public void begin() {
        String productId = view.readProductId();
        if (productId.isBlank()) {
            System.out.println("Product ID must not be empty.");
            return;
        }
        int minOrders = view.readMinDistinctOrders();
        List<CustomerProductOrderCount> customers = service.getCustomersWithMinDistinctPurchaseOrdersForProduct(
                productId,
                minOrders);
        for (CustomerProductOrderCount cp : customers) {
            System.out.println(cp.customer() + " " + cp.productOrderCount());
        }
    }
}
