package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Query;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;

import static org.neo4j.driver.Values.parameters;

import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.entity.LineItem;

public class LineItemDaoImpl implements LineItemDao {

    private final Driver driver;

    public LineItemDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        String queryString = """
                MATCH (p:Product {id: $productId}), (o:PurchaseOrder {id: $orderId})
                MERGE (o)-[l:CONTAINS {lineNumber: $lineNumber, quantity: $quantity}]->(p)
                RETURN l;
                """;
        try (Session session = driver.session()) {
            session.executeWrite(tx -> {
                Query query = new Query(
                        queryString,
                        parameters("orderId", lineItem.getOrderId(),
                                "lineNumber", lineItem.getLineNumber(),
                                "productId", lineItem.getProductId(),
                                "quantity", lineItem.getQuantity()));
                Result result = tx.run(query);
                return result.toString(); // doesn't matter what this return value is?
            });
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH (o:PurchaseOrder {id: $orderId})-[l:CONTAINS{lineNumber: $lineNumber}]->(p:Product) RETURN p.id AS productId, l.quantity AS quantity",
                        parameters("orderId", purchaseOrderId, "lineNumber", lineNumber));
                if (result.hasNext()) {
                    Record record = result.next();
                    String objProductId = record.get("productId").asString();
                    int objQuantity = record.get("quantity").asInt();
                    LineItem lineItem = new LineItem(purchaseOrderId, lineNumber, objProductId, objQuantity);
                    return lineItem;
                } else {
                    return null;
                }
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(
                        "MATCH (o:PurchaseOrder {id: $orderId})-[l:CONTAINS]->(p:Product) RETURN l.lineNumber as lineNumber, l.quantity AS quantity, p.id AS productId",
                        parameters("orderId", purchaseOrderId));
                List<LineItem> allLineItems = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    int objLineNumber = record.get("lineNumber").asInt();
                    String objProductId = record.get("productId").asString();
                    int objQuantity = record.get("quantity").asInt();
                    allLineItems.add(new LineItem(purchaseOrderId, objLineNumber, objProductId, objQuantity));
                }
                return allLineItems;
            });
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run(
                    "MATCH (o:PurchaseOrder {id: $orderId})-[l:CONTAINS{lineNumber: $lineNumber}]->() SET l.quantity = $newQuantity",
                    parameters("orderId", lineItem.getOrderId(),
                            "lineNumber", lineItem.getLineNumber(),
                            "newQuantity", lineItem.getQuantity()))
                    .consume());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        try (Session session = driver.session()) {
            session.executeWrite(
                    tx -> tx.run(
                            "MATCH (o:PurchaseOrder {id: $orderId})-[l:CONTAINS{lineNumber: $lineNumber}]->() DELETE l",
                            parameters("orderId", purchaseOrderId, "lineNumber", lineNumber)).consume());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
