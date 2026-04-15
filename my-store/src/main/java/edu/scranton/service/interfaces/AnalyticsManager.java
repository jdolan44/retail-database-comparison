package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public interface AnalyticsManager {

    public List<CustomerProductOrderCount> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId,
            int minOrders);

    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN);

    public List<CustomerSpending> getTopSpendingCustomers(int topN);
}
