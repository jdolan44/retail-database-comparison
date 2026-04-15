package edu.scranton.database.implementations;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Query;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;

import static org.neo4j.driver.Values.parameters;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;

public class PurchaseOrderDaoImpl implements PurchaseOrderDao {

    private final Driver driver;

    public PurchaseOrderDaoImpl(Driver driver) {
        this.driver = driver;
    }

    // TODO customer id doesn't need to be stored with the order. see below query.
    @Override
    public boolean addPurchaseOrder(PurchaseOrder purchaseOrder) {
        try (Session session = driver.session()) {
            // create the node
            session.executeWrite(tx -> {
                Query query = new Query(
                        "CREATE (p:Purchase_Order {id: $id, customerId: $customerId, orderDate: $orderDate}) RETURN p.id",
                        parameters("id", purchaseOrder.getId(),
                                "customerId", purchaseOrder.getCustomerId(),
                                "orderDate", purchaseOrder.getOrderDate()));
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created PurchaseOrder: " + purchaseOrder.getId());
            // connect it to the appropriate customerId
            session.executeWrite(tx -> {
                Query query = new Query(
                        "MATCH (p:Purchase_Order {id: $orderId}), (c:Customer {id: $customerId}) CREATE (c)-[:MADE]->(p);",
                        parameters("orderId", purchaseOrder.getId(),
                                "customerId", purchaseOrder.getCustomerId()));
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created relationship between PurchaseOrder " + purchaseOrder.getId() + "and Customer "
                    + purchaseOrder.getCustomerId());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for adding PurchaseOrder: " + purchaseOrder.getId());
            return false;
        }
    }

    // TODO fix datetime issue here.
    @Override
    public PurchaseOrder getPurchaseOrderById(String id) {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH (c:Customer)-[:PLACES]->(p:PurchaseOrder {id: $id}) RETURN p.id AS id, c.id AS customerId, p.orderDate AS orderDate",
                        parameters("id", id));
                if (result.hasNext()) {
                    Record record = result.next();
                    String objId = record.get("id").asString();
                    String objCustomerId = record.get("customerId").asString();
                    LocalDateTime objOrderDate = LocalDateTime.now();// record.get("orderDate").asLocalDateTime();
                    PurchaseOrder purchaseOrder = new PurchaseOrder(objId, objCustomerId, objOrderDate);
                    System.out.println("PurchaseOrder with ID " + record.get("id").asString());
                    return purchaseOrder;
                } else {
                    System.out.println("PurchaseOrder not found.");
                    return null;
                }
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding PurchaseOrder: " + id);
            e.printStackTrace();
            return null;
        }
    }

    // TODO broken...
    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (p:PurchaseOrder) RETURN p");
                List<PurchaseOrder> allOrders = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    String objId = record.get("id").asString();
                    String objCustomerId = record.get("customerId").asString();
                    LocalDateTime objOrderDate = record.get("orderDate").asLocalDateTime();
                    PurchaseOrder purchaseOrder = new PurchaseOrder(objId, objCustomerId, objOrderDate);
                    allOrders.add(purchaseOrder);
                    System.out.println("PurchaseOrder with ID " + record.get("id").asString());
                }
                System.out.println("End of list.");
                return allOrders;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding all PurchaseOrders.");
        }
        return null;
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (p:PurchaseOrder {customerId: $customerId}) RETURN p.id",
                        parameters("customerId", customerId));
                List<PurchaseOrder> allOrders = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    String objId = record.get("id").asString();
                    String objCustomerId = record.get("customerId").asString();
                    LocalDateTime objOrderDate = record.get("orderDate").asLocalDateTime();
                    PurchaseOrder purchaseOrder = new PurchaseOrder(objId, objCustomerId, objOrderDate);
                    allOrders.add(purchaseOrder);
                    System.out.println("PurchaseOrder with ID " + record.get("id").asString());
                }
                System.out.println("End of list.");
                return allOrders;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding PurchaseOrder with customerId: " + customerId);
        }
        return null;
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run(
                    "MATCH (p:PurchaseOrder {id: $id}) SET p = {orderDate = $newOrderDate}",
                    parameters("id", purchaseOrder.getId(),
                            "newOrderDate", purchaseOrder.getOrderDate()))
                    .consume());
            System.out.println("Updated PurchaseOrder: " + purchaseOrder.getId());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for update PurchaseOrder: " + purchaseOrder.getId());
            return false;
        }
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (p:PurchaseOrder {id: $id}) DETACH DELETE p",
                    parameters("id", id)).consume());
            System.out.println("Deleted PurchaseOrder: " + id);
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for delete PurchaseOrder: " + id);
            return false;
        }
    }
}
