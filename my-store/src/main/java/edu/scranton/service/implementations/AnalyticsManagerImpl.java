package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.database.Repository;
import edu.scranton.entity.Customer;
import edu.scranton.service.interfaces.AnalyticsManager;

public class AnalyticsManagerImpl implements AnalyticsManager {

    private final Repository repository;

    public AnalyticsManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders) {
        return repository.getCustomersWithMinDistinctPurchaseOrdersForProduct(productId, minOrders);
    }
}
