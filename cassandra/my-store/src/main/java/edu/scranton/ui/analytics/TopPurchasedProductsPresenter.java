package edu.scranton.ui.analytics;

import java.util.List;
import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.transfer.ProductPurchaseCount;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.analytics.views.TopPurchasedProductsView;

public class TopPurchasedProductsPresenter {
    private final Service service;
    private final TopPurchasedProductsView view;

    public TopPurchasedProductsPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.view = new TopPurchasedProductsView(scanner);
    }

    public void begin() {
        PromptDialogs.section("Top purchased products");
        int topN = view.readTopN();
        List<ProductPurchaseCount> products = service.getTopPurchasedProducts(topN);
        if (products == null || products.isEmpty()) {
            view.displayMessage("(No products to show.)");
            return;
        }
        PromptDialogs.subheading("Rows");
        view.displayRows(products);
    }
}
