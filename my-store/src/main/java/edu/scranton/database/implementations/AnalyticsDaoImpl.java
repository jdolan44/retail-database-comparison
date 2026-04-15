package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;

public class AnalyticsDaoImpl implements AnalyticsDao {

    private final Driver driver;

    public AnalyticsDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders) {
        return new ArrayList<>();
    }

    @Override
    public List<Product> getTopPurchasedProducts(int topN) {
        return new ArrayList<>();
    }

    @Override
    public List<Customer> getTopSpendingCustomers(int topN) {
        return new ArrayList<>();
    }
}
