package edu.scranton.database.implementations;

import static com.mongodb.client.model.Filters.gte;
import static com.mongodb.client.model.Aggregates.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Projections;

import org.bson.Document;
import org.bson.types.ObjectId;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class AnalyticsDaoMongo implements AnalyticsDao {

    private final MongoCollection<Document> lineItemCollection;

    public AnalyticsDaoMongo(MongoDatabase driver) {
        this.lineItemCollection = driver.getCollection("lineItems");

    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        // who bought product X in at least minOrders distinct purchase orders:
        /*
         * -get all line items with the given product ID
         * -group by orderId to identify distinct orders containing the product
         * -lookup purchase order to get customer ID
         * -group by customer to count distinct orders
         * -return all customers with >= minOrders
         */
        List<CustomerProductOrderCount> result = new ArrayList<>();
        try {
            AggregateIterable<Document> docs = lineItemCollection
                    .aggregate(Arrays.asList(
                            // only get line items for the given product
                            match(Filters.eq("productId", new ObjectId(productId))),
                            // group by orderId to identify distinct orders containing this product
                            group("$orderId", Accumulators.sum("count", 1)),
                            // lookup the purchase order to get customer ID
                            lookup("purchaseOrders", "_id", "_id", "order"),
                            unwind("$order"),
                            // group by customer and count distinct orders
                            group(
                                    "$order.customerId",
                                    Accumulators.sum("distinctOrders", 1)),
                            match(gte("distinctOrders", minOrders)),
                            // get customer info
                            lookup("customers", "_id", "_id", "customer"),
                            unwind("$customer")

                    ));
            for (Document doc : docs) {
                int totalOrders = doc.getInteger("distinctOrders");
                Customer c = documentToCustomer(doc.get("customer", Document.class));
                result.add(new CustomerProductOrderCount(c, totalOrders));
            }
        } catch (Exception e) {
        }

        return result;
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        // most commonly purchased products
        /*
         * go through all line items, find the most common product IDs, return those
         * products
         */
        List<ProductPurchaseCount> result = new ArrayList<>();
        try {
            AggregateIterable<Document> docs = lineItemCollection
                    .aggregate(Arrays.asList(
                            group(
                                    "$productId",
                                    Accumulators.sum("totalOrdered", 1)),
                            sort(Sorts.descending("totalOrdered")),
                            limit(topN),
                            // get product info
                            lookup("products", "_id", "_id", "product"),
                            unwind("$product")));
            for (Document doc : docs) {
                int totalOrders = doc.getInteger("totalOrdered");
                Product p = documentToProduct(doc.get("product", Document.class));
                result.add(new ProductPurchaseCount(p, totalOrders));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        // who spent the most?
        /*
         * 3 lookups probably...
         */
        List<CustomerSpending> result = new ArrayList<>();
        try {
            AggregateIterable<Document> docs = lineItemCollection
                    .aggregate(Arrays.asList(
                            // lookup product to get price for each line item
                            lookup("products", "productId", "_id", "product"),
                            unwind("$product"),
                            // calculate spending per line item (quantity * price)
                            project(
                                    Projections.fields(
                                            Projections.include("orderId"),
                                            Projections.computed(
                                                    "spending",
                                                    new Document("$multiply", Arrays.asList(
                                                            "$quantity",
                                                            new Document("$toDouble", "$product.price")))))),
                            // get purchase order for each
                            lookup("purchaseOrders", "orderId", "_id", "order"),
                            unwind("$order"),
                            // group by customer and sum total spending
                            group(
                                    "$order.customerId",
                                    Accumulators.sum("totalSpending", "$spending")),
                            // sort by total spending descending
                            sort(Sorts.descending("totalSpending")),
                            limit(topN),
                            // lookup customer info
                            lookup("customers", "_id", "_id", "customer"),
                            unwind("$customer")
                    // end aggregation
                    ));
            for (Document doc : docs) {
                double spending = doc.getDouble("totalSpending");
                Customer c = documentToCustomer(doc.get("customer", Document.class));
                result.add(new CustomerSpending(c, spending));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    private Customer documentToCustomer(Document doc) {
        String id = doc.getObjectId("_id").toString();
        String name = doc.getString("name");
        String address = doc.getString("address");
        return new Customer(id, name, address);
    }

    private Product documentToProduct(Document doc) {
        String id = doc.getObjectId("_id").toString();
        String name = doc.getString("name");
        String description = doc.getString("description");
        double price = Double.parseDouble(doc.get("price").toString());
        return new Product(id, name, description, price);
    }
}
