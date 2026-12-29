package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.Row;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoCassandra implements AnalyticsDao {

    private final CqlSession session;
    private final CustomerDao customerDao;
    private final ProductDao productDao;

    public AnalyticsDaoCassandra(CqlSession session) {
        this.session = session;
        this.customerDao = new CustomerDaoCassandra(session);
        this.productDao = new ProductDaoCassandra(session);
    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        String query = "SELECT customer_id, total_bought FROM customer_product_order_counts WHERE product_id = ? AND total_bought >= ?";
        try {
            ArrayList<CustomerProductOrderCount> result = new ArrayList<>();
            for (Row row : session.execute(query, UUID.fromString(productId), minOrders)) {
                int orderCount = row.getInt("total_bought");
                // get customer info
                String customerId = row.getUuid("customer_id").toString();
                Customer c = customerDao.getCustomerById(customerId).get();
                result.add(new CustomerProductOrderCount(c, orderCount));
            }
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        String query = "SELECT product_id, total_bought FROM top_purchased_products WHERE category = 'all' LIMIT ?";
        try {
            ArrayList<ProductPurchaseCount> result = new ArrayList<>();
            for (Row row : session.execute(query, topN)) {
                int totalBought = row.getInt("total_bought");
                // get customer info
                String productId = row.getUuid("product_id").toString();
                Product p = productDao.getProductById(productId).get();
                result.add(new ProductPurchaseCount(p, totalBought));
            }
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        String query = "SELECT customer_id, total_spent FROM top_spenders WHERE region = 'global' LIMIT ?";
        try {
            ArrayList<CustomerSpending> result = new ArrayList<>();
            for (Row row : session.execute(query, topN)) {
                double spending = row.getBigDecimal("total_spent").doubleValue();
                // get customer info
                String customerId = row.getUuid("customer_id").toString();
                Customer c = customerDao.getCustomerById(customerId).get();
                result.add(new CustomerSpending(c, spending));
            }
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
