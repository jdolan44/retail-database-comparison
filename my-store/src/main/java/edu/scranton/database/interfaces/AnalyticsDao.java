package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;

public interface AnalyticsDao {
    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders);

    public List<Product> getTopPurchasedProducts(int topN);

    public List<Customer> getTopSpendingCustomers(int topN);
}
