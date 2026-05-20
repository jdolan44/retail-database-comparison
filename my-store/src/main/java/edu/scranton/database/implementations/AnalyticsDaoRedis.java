package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.resps.Tuple;

public class AnalyticsDaoRedis implements AnalyticsDao {

    private final JedisPool pool;
    private final String ORDER_COUNT_KEY = "product_order_count:"; // add on productID
    private final String CUST_SPENDING_KEY = "top_spenders";
    private final String TOP_PRODUCTS_KEY = "top_products";
    private final CustomerDao custDao;
    private final ProductDao prodDao;

    public AnalyticsDaoRedis(JedisPool pool) {
        this.pool = pool;
        this.custDao = new CustomerDaoRedis(pool);
        this.prodDao = new ProductDaoRedis(pool);
    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        // ZREVRANGE order_counts:prodID 0 minOrders-1 BYSCORE WITHSCORES
        List<Tuple> prod_order_counts = new ArrayList<>();
        try (Jedis jedis = pool.getResource()) {
            prod_order_counts = jedis.zrevrangeByScoreWithScores(ORDER_COUNT_KEY + productId,
                    0, minOrders - 1);
        }
        List<CustomerProductOrderCount> result = new ArrayList<>();

        // extract customer info per customer
        for (Tuple t : prod_order_counts) {
            String custId = t.getElement();
            int orders = (int) t.getScore();
            Optional<Customer> c = custDao.getCustomerById(custId);
            if (!c.isEmpty()) {
                result.add(new CustomerProductOrderCount(c.get(), orders));
            } else {
                System.out.println("customer not found");
            }
        }

        return result;

    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        // ZREVRANGE top_products 0 topN-1 WITHSCORES
        List<Tuple> prodPurchaseCounts = new ArrayList<>();
        try (Jedis jedis = pool.getResource()) {
            prodPurchaseCounts = jedis.zrevrangeWithScores(TOP_PRODUCTS_KEY,
                    0, topN - 1);
        }
        List<ProductPurchaseCount> result = new ArrayList<>();

        // extract customer info per customer
        for (Tuple t : prodPurchaseCounts) {
            String prodId = t.getElement();
            int count = (int) t.getScore();
            Optional<Product> p = prodDao.getProductById(prodId);
            if (!p.isEmpty()) {
                result.add(new ProductPurchaseCount(p.get(), count));
            }
        }

        return result;
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        // ZREVRANGE customer_spending 0 topN-1 WITHSCORES
        List<Tuple> custSpending = new ArrayList<>();
        try (Jedis jedis = pool.getResource()) {
            custSpending = jedis.zrevrangeWithScores(CUST_SPENDING_KEY,
                    0, topN - 1);
        }
        List<CustomerSpending> result = new ArrayList<>();

        // extract customer info per customer
        for (Tuple t : custSpending) {
            String custId = t.getElement();
            double spending = t.getScore();
            Optional<Customer> c = custDao.getCustomerById(custId);
            if (!c.isEmpty()) {
                result.add(new CustomerSpending(c.get(), spending));
            }
        }

        return result;
    }
}
