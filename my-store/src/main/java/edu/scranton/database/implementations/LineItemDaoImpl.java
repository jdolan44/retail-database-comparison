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
        try (Session session = driver.session()) {
            // create the node
            session.executeWrite(tx -> {
                Query query = new Query(
            "CREATE (i:LineItem {orderId: $orderId, lineNumber: $lineNumber, productId: $productId, quantity: $quantity}) RETURN i.orderId, i.lineNumber",
                    parameters("orderId", lineItem.getOrderId(), 
                                "lineNumber", lineItem.getLineNumber(), 
                                "productId", lineItem.getProductId(),
                                "quantity", lineItem.getQuantity()
                    )
                );
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created LineItem: Order " + lineItem.getOrderId() + ", line " + lineItem.getLineNumber());
            // connect it to the appropriate PurchaseOrder
            session.executeWrite(tx -> {
                Query query = new Query(
                "MATCH (i:LineItem {orderId: $orderId, lineNumber: $lineNumber}), (p:PurchaseOrder {id: $id}) CREATE (p)-[:HAS]->(i);",
                    parameters("orderId", lineItem.getOrderId(), 
                                                "lineNumber", lineItem.getLineNumber(),
                                                "id", lineItem.getOrderId()
                    )
                );
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created relationship between LineItem " + lineItem.getOrderId() + ", line number " + lineItem.getLineNumber() + "and PurchaseOrder " + lineItem.getOrderId());
            // connect it to the appropriate Product
            session.executeWrite(tx -> {
                Query query = new Query(
                "MATCH (i:LineItem {orderId: $orderId, lineNumber: $lineNumber}), (p:Product {id: $productId}) CREATE (i)-[:CONTAINS]->(p);",
                    parameters("orderId", lineItem.getOrderId(), 
                                                "lineNumber", lineItem.getLineNumber(),
                                                "productId", lineItem.getProductId()
                    )
                );
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created relationship between LineItem " + lineItem.getOrderId() + ", line number " + lineItem.getLineNumber() + "and Product " + lineItem.getProductId());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for adding LineItem: Order " + lineItem.getOrderId() + ", line " + lineItem.getLineNumber());
            return false;
        }
    }

    @Override
    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
       try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (i:LineItem {orderId: $orderId, lineNumber: $lineNumber}) RETURN i.orderId, i.lineNumber",
                        parameters("orderId", purchaseOrderId, "lineNumber", lineNumber)
                );
                if (result.hasNext()) {
                    Record record = result.next();
                    String objOrderId = record.get("orderId").asString();
                    int objLineNumber = record.get("lineNumber").asInt();
                    String objProductId = record.get("productId").asString();
                    int objQuantity = record.get("quantity").asInt();
                    LineItem lineItem = new LineItem(objOrderId, objLineNumber, objProductId, objQuantity);
                    System.out.println("LineItem: OrderID " + record.get("id").asString() + ", line number " + record.get("lineNumber").asInt());
                    return lineItem;
                } else {
                    System.out.println("LineItem not found.");
                    return null;
                }
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding LineItem: Order " + purchaseOrderId + ", line number " + lineNumber);
        }
        return null;
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
       try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (i:LineItem {orderId: $orderId}) RETURN i.orderId, i.lineNumber",
                        parameters("orderId", purchaseOrderId));
                List<LineItem> allLineItems = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    String objOrderId = record.get("orderId").asString();
                    int objLineNumber = record.get("lineNumber").asInt();
                    String objProductId = record.get("productId").asString();
                    int objQuantity = record.get("quantity").asInt();
                    LineItem lineItem = new LineItem(objOrderId, objLineNumber, objProductId, objQuantity);
                    allLineItems.add(lineItem);
                    System.out.println("LineItem: OrderID " + record.get("id").asString() + ", line number " + record.get("lineNumber").asInt());
                } 
                System.out.println("End of list.");
                return allLineItems;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding LineItems with orderId: " + purchaseOrderId);
        }
        return null;
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run(
                "MATCH (i:LineItem {orderId: $orderId, lineNumber: $lineNumber}) SET i = {quantity = $newQuantity}",
                parameters("orderId", lineItem.getOrderId(),
                            "lineNumber", lineItem.getLineNumber(), 
                            "newQuantity", lineItem.getQuantity()
                )
            ).consume());
            System.out.println("Updated LineItem: Order " + lineItem.getOrderId() + ", line " + lineItem.getLineNumber());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for update LineItem: Order " + lineItem.getOrderId() + ", line " + lineItem.getLineNumber());
            return false;
        }
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (i:LineItem {orderId: $orderId, lineNumber: $lineNumber}) DETACH DELETE i",
                parameters("orderId", purchaseOrderId, "lineNumber", lineNumber)
            ).consume());
            System.out.println("Deleted LineItem: Order " + purchaseOrderId + ", line " + lineNumber);
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for delete LineItem: Order " + purchaseOrderId + ", line " + lineNumber);
            return false;
        }
    }
}
