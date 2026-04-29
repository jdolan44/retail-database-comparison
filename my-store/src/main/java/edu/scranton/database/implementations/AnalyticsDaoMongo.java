package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoMongo implements AnalyticsDao {

    private final MongoDatabase driver;
    private final MongoCollection<Document> customerCollection;
    private final MongoCollection<Document> lineItemCollection;
    private final MongoCollection<Document> productCollection;

    public AnalyticsDaoMongo(MongoDatabase driver) {
        this.driver = driver;
        this.customerCollection = driver.getCollection("customers");
        this.lineItemCollection = driver.getCollection("lineItems");
        this.productCollection = driver.getCollection("product");
    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        // who bought product X more than 5 times:
        /*
         * -get all line items with the given product ID
         * -group by customer IDs
         * - return all customers > minOrders
         */

        return new ArrayList<>(); // TODO
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        // most commonly purchased products
        /*
         * go through all line items, find the most common product IDs, return those
         * products
         */
        return new ArrayList<>(); // TODO
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        // who spent the most?
        /*
         * 
         */
        return new ArrayList<>(); // TODO
    }
}
