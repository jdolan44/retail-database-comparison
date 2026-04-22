package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoMongo implements AnalyticsDao {

    private final MongoDatabase driver;

    public AnalyticsDaoMongo(MongoDatabase driver) {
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
