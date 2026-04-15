package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.Customer;

public interface AnalyticsDao {
    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders);
}
