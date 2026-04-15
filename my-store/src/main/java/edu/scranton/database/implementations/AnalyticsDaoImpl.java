package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;

public class AnalyticsDaoImpl implements AnalyticsDao {

    private final Driver driver;

    public AnalyticsDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public List<Customer> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId, int minOrders) {
        /*
         * MATCH
         * (c:Customer)-[:PLACES]->(o:PurchaseOrder)-[l:CONTAINS]->(p:Product{id:"3"})
         * WITH c, count(l) AS orderCount WHERE orderCount >= 1 RETURN c, orderCount;
         */
        return new ArrayList<>();
    }

    @Override
    public List<Product> getTopPurchasedProducts(int topN) {
        /*
         * MATCH ()-[l:CONTAINS]->(p:Product) return p.id, count(l) AS count
         * ORDER BY count DESC LIMIT $topN;
         * 
         * or... sum(l.quantity) will factor in quantity.
         * 
         * but... how should we return the count?
         */
        return new ArrayList<>();

    }

    @Override
    public List<Customer> getTopSpendingCustomers(int topN) {
        /*
         * MATCH (c:Customer)-[:PLACES]->(o:PurchaseOrder)-[l:CONTAINS]->(p:Product)
         * RETURN c.id, sum(l.quantity * p.price) AS total ORDER BY total DESC LIMIT
         * $topN;
         */
        return new ArrayList<>();
    }
}
