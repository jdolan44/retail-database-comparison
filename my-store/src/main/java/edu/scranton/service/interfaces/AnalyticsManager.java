package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.Customer;

public interface AnalyticsManager {

    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders);
}
