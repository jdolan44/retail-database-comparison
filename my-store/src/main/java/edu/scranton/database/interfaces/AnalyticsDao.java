package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public interface AnalyticsDao {
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders);

    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN);

    public List<CustomerSpending> getTopSpendingCustomers(int topN);
}
