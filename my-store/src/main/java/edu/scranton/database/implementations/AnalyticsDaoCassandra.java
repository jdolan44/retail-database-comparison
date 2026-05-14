package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoCassandra implements AnalyticsDao {

    public AnalyticsDaoCassandra() {

    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        return new ArrayList<>();
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        return new ArrayList<>();
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        return new ArrayList<>();
    }
}
