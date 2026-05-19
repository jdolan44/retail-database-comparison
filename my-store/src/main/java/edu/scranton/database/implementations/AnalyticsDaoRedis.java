package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;
import redis.clients.jedis.JedisPool;

public class AnalyticsDaoRedis implements AnalyticsDao {

    private final JedisPool pool;

    public AnalyticsDaoRedis(JedisPool pool) {
        this.pool = pool;
    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        // ZREVRANGE order_counts:prodID 0 minOrders-1 BYSCORE WITHSCORES
        return new ArrayList<>();
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        // ZREVRANGE top_products 0 topN-1 WITHSCORES
        return new ArrayList<>();
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        // ZREVRANGE customer_spending 0 topN-1 WITHSCORES
        return new ArrayList<>();
    }
}
