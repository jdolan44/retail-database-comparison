package edu.scranton.ui.analytics;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.service.Service;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.ui.analytics.views.TopSpendingCustomersView;

public class TopSpendingCustomersPresenter {
    private final Service service;
    private final TopSpendingCustomersView view;

    public TopSpendingCustomersPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.view = new TopSpendingCustomersView(scanner);
    }

    public void begin() {
        int topN = view.readTopN();
        List<CustomerSpending> customers = service.getTopSpendingCustomers(topN);
        view.displayCustomers(customers);
    }
}
