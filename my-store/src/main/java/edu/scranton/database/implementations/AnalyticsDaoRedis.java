package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoRedis implements AnalyticsDao {

    // private final CustomerDao customerDao;
    // private final ProductDao productDao;

    public AnalyticsDaoRedis() {
        // this.customerDao = new CustomerDaoCassandra(session);
        // this.productDao = new ProductDaoCassandra(session);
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
