package edu.scranton.ui.analytics;

import java.util.List;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.analytics.views.TopSpendingCustomersView;

public class TopSpendingCustomersPresenter {
    private final Service service;
    private final TopSpendingCustomersView view;

    public TopSpendingCustomersPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.view = new TopSpendingCustomersView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Top spending customers");
        int topN = view.readTopN();
        List<CustomerSpending> customers = service.getTopSpendingCustomers(topN);
        if (customers == null || customers.isEmpty()) {
            view.displayMessage("(No customers to show.)");
            return;
        }
        PromptDialogs.subheading("Rows");
        view.displayRows(customers);
    }
}
