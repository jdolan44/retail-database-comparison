package edu.scranton.database.implementations;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Query;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.types.Node;

import static org.neo4j.driver.Values.parameters;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;

public class PurchaseOrderDaoImpl implements PurchaseOrderDao {

    private final Driver driver;

    public PurchaseOrderDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public boolean addPurchaseOrder(PurchaseOrder purchaseOrder) {
        try (Session session = driver.session()) {
            // create the node
            session.executeWrite(tx -> {
                Query query = new Query(
                        "MATCH (c:Customer {id: $customerId}) MERGE (c)-[:PLACES]->(p:PurchaseOrder {id: $id, orderDate: $orderDate}) RETURN p.id",
                        parameters("id", purchaseOrder.getId(),
                                "customerId", purchaseOrder.getCustomerId(),
                                "orderDate", purchaseOrder.getOrderDate()));
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            return true;
        } catch (Exception e) {
            return false;
        }
    }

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
                    LocalDateTime objOrderDate = record.get("orderDate").asLocalDateTime();
                    return new PurchaseOrder(objId, objCustomerId, objOrderDate);
                } else {
                    return null;
                }
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH (c:Customer)-[:PLACES]->(p:PurchaseOrder) RETURN p.id AS id, c.id AS customerId, p.orderDate as orderDate");
                List<PurchaseOrder> allOrders = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    String objId = record.get("id").asString();
                    String objCustomerId = record.get("customerId").asString();
                    LocalDateTime objOrderDate = record.get("orderDate").asLocalDateTime();
                    allOrders.add(new PurchaseOrder(objId, objCustomerId, objOrderDate));
                }
                return allOrders;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run("MATCH (c:Customer{id:$customerId})-[:PLACES]->(p:PurchaseOrder) RETURN p",
                        parameters("customerId", customerId));
                List<PurchaseOrder> allOrders = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node p = record.get("p").asNode();
                    String objId = p.get("id").asString();
                    LocalDateTime objOrderDate = p.get("orderDate").asLocalDateTime();
                    allOrders.add(new PurchaseOrder(objId, customerId, objOrderDate));
                }
                return allOrders;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run(
                    "MATCH (p:PurchaseOrder {id: $id}) SET p.orderDate = $newOrderDate",
                    parameters("id", purchaseOrder.getId(),
                            "newOrderDate", purchaseOrder.getOrderDate()))
                    .consume());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (p:PurchaseOrder {id: $id}) DETACH DELETE p",
                    parameters("id", id)).consume());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
