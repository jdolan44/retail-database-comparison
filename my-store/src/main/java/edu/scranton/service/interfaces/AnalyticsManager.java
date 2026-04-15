package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;

public interface AnalyticsManager {

    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders);

    public List<Product> getTopPurchasedProducts(int topN);

    public List<Customer> getTopSpendingCustomers(int topN);
}
