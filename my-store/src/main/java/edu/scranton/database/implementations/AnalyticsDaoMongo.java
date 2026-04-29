package edu.scranton.database.implementations;

import static com.mongodb.client.model.Filters.gt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;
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
        // who bought product X more than 5 times:
        /*
         * -get all line items with the given product ID
         * -group by customer IDs
         * - return all customers > minOrders
         */
        List<CustomerProductOrderCount> result = new ArrayList<>();
        try {
            AggregateIterable<Document> docs = lineItemCollection
                    .aggregate(Arrays.asList(
                            // only get line items for the given product
                            Aggregates.match(
                                    Filters.eq("productId", new ObjectId(productId))),
                            // get all purchase orders with the same id
                            Aggregates.lookup("purchaseOrder", "orderId", "_id", "order"),
                            Aggregates.unwind("$order"),
                            Aggregates.group(
                                    "$order.customerId",
                                    Accumulators.sum("totalPurchased", "$quantity")),
                            Aggregates.match(gt("totalPurchased", minOrders)),
                            // get customer info
                            Aggregates.lookup("customers", "_id", "_id", "customer"),
                            Aggregates.unwind("$customer")

                    ));
            for (Document doc : docs) {
                int totalOrders = doc.getInteger("totalPurchased");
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
                            Aggregates.group(
                                    "$productId",
                                    Accumulators.sum("totalOrdered", 1)),
                            Aggregates.sort(Sorts.descending("totalOrdered")),
                            Aggregates.limit(topN),
                            // get product info
                            Aggregates.lookup("products", "_id", "_id", "product"),
                            Aggregates.unwind("$product")));
            for (Document doc : docs) {
                System.out.println(doc);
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
                            Aggregates.lookup("products", "productId", "_id", "product"),
                            Aggregates.unwind("$product"),
                            // calculate spending per line item (quantity * price)
                            Aggregates.project(
                                    Projections.fields(
                                            Projections.include("orderId"),
                                            Projections.computed(
                                                    "spending",
                                                    new Document("$multiply", Arrays.asList(
                                                            "$quantity",
                                                            new Document("$toDouble", "$product.price")))))),
                            // get purchase order for each
                            Aggregates.lookup("purchaseOrder", "orderId", "_id", "order"),
                            Aggregates.unwind("$order"),
                            // group by customer and sum total spending
                            Aggregates.group(
                                    "$order.customerId",
                                    Accumulators.sum("totalSpending", "$spending")),
                            // sort by total spending descending
                            Aggregates.sort(Sorts.descending("totalSpending")),
                            Aggregates.limit(topN),
                            // lookup customer info
                            Aggregates.lookup("customers", "_id", "_id", "customer"),
                            Aggregates.unwind("$customer")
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
