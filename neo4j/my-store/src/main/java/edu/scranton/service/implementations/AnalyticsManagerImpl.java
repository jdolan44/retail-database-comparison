package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.database.Repository;
import edu.scranton.service.interfaces.AnalyticsManager;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsManagerImpl implements AnalyticsManager {

    private final Repository repository;

    public AnalyticsManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public List<CustomerProductOrderCount> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId,
            int minOrders) {
        return repository.getCustomersWithMinDistinctPurchaseOrdersForProduct(productId, minOrders);
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        return repository.getTopPurchasedProducts(topN);
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        return repository.getTopSpendingCustomers(topN);
    }
}
