package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.types.Node;
import org.neo4j.driver.Record;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

import static org.neo4j.driver.Values.parameters;

public class AnalyticsDaoImpl implements AnalyticsDao {

    private final Driver driver;

    public AnalyticsDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public List<CustomerProductOrderCount> getCustomerProductOrderCounts(String productId, int minOrders) {
        /*
         * MATCH
         * (c:Customer)-[:PLACES]->(o:PurchaseOrder)-[l:CONTAINS]->(p:Product{id:"3"})
         * WITH c, count(l) AS orderCount WHERE orderCount >= 1 RETURN c, orderCount;
         * 
         * return customerOrders (Customer, int)
         */
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH (c:Customer)-[:PLACES]->(o:PurchaseOrder)-[l:CONTAINS]->(p:Product{id:$productId}) WITH c, count(l) AS orderCount WHERE orderCount >= $minOrders RETURN c, orderCount;",
                        parameters("productId", productId, "minOrders", minOrders));
                List<CustomerProductOrderCount> topCustomerslist = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node c = record.get("c").asNode();
                    String custID = c.get("id").asString();
                    String custName = c.get("name").asString();
                    String custAddr = c.get("address").asString();
                    Customer customer = new Customer(custID, custName, custAddr);
                    int orderCount = record.get("orderCount").asInt();
                    topCustomerslist.add(new CustomerProductOrderCount(customer, orderCount));
                }
                System.out.println("End of list.");
                return topCustomerslist;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding top spending customers.");
            return null;
        }
    }

    @Override
    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        /*
         * MATCH ()-[l:CONTAINS]->(p:Product) return p.id, count(l) AS count
         * ORDER BY count DESC LIMIT $topN;
         * 
         * or... sum(l.quantity) will factor in quantity.
         * 
         * but... how should we return the count?
         * 
         * return ProductPurchases (Product, int)
         */
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH ()-[l:CONTAINS]->(p:Product) return p, count(l) AS count ORDER BY count DESC LIMIT $topN;",
                        parameters("topN", topN));
                List<ProductPurchaseCount> topCustomerslist = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node p = record.get("p").asNode();
                    String prodID = p.get("id").asString();
                    String prodName = p.get("name").asString();
                    String prodDesc = p.get("description").asString();
                    double prodPrice = p.get("price").asDouble();
                    Product product = new Product(prodID, prodName, prodDesc, prodPrice);
                    int purchaseCount = record.get("count").asInt();
                    topCustomerslist.add(new ProductPurchaseCount(product, purchaseCount));
                }
                System.out.println("End of list.");
                return topCustomerslist;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding top spending customers.");
            return null;
        }

    }

    @Override
    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH (c:Customer)-[:PLACES]->(o:PurchaseOrder)-[l:CONTAINS]->(p:Product) RETURN c, sum(l.quantity * p.price) AS total ORDER BY total DESC LIMIT $topN;",
                        parameters("topN", topN));
                List<CustomerSpending> topCustomerslist = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node c = record.get("c").asNode();
                    String custID = c.get("id").asString();
                    String custName = c.get("name").asString();
                    String custAddr = c.get("address").asString();
                    Customer customer = new Customer(custID, custName, custAddr);
                    double spending = record.get("total").asDouble();
                    topCustomerslist.add(new CustomerSpending(customer, spending));
                }
                System.out.println("End of list.");
                return topCustomerslist;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding top spending customers.");
            return null;
        }
    }
}
