package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoMongo implements AnalyticsDao {

    private final Driver driver; // TODO

    public AnalyticsDaoMongo(Driver driver) {
        this.driver = driver;
    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        return new ArrayList<>(); // TODO
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        return new ArrayList<>(); // TODO
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        return new ArrayList<>(); // TODO
    }
}
