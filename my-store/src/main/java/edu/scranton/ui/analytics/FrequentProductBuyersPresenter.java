package edu.scranton.ui.analytics;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.analytics.views.FrequentProductBuyersView;
import edu.scranton.ui.line_item.ProductIdPrompt;

public class FrequentProductBuyersPresenter {
    private final Service service;
    private final Scanner scanner;
    private final FrequentProductBuyersView view;

    public FrequentProductBuyersPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.view = new FrequentProductBuyersView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Frequent product buyers");
        Optional<String> productId = ProductIdPrompt.readExistingProductId(service, scanner, true);
        if (productId.isEmpty()) {
            view.displayMessage("Cancelled.");
            return;
        }
        int minOrders = view.readMinDistinctOrders();
        List<CustomerProductOrderCount> rows = service.getCustomersWithMinDistinctPurchaseOrdersForProduct(
                productId.get(), minOrders);
        if (rows == null || rows.isEmpty()) {
            view.displayMessage("(No customers matched.)");
            return;
        }
        PromptDialogs.subheading("Rows");
        view.displayRows(rows);
    }
}
