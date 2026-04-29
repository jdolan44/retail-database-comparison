package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.and;

import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.entity.LineItem;

public class LineItemDaoMongo implements LineItemDao {

    private final MongoCollection<Document> lineItemCollection;

    public LineItemDaoMongo(MongoDatabase driver) {
        this.lineItemCollection = driver.getCollection("lineItems");
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        try {
            Document newLineItem = new Document("orderId", new ObjectId(lineItem.getOrderId()))
                    .append("lineNumber", lineItem.getLineNumber())
                    .append("productId", new ObjectId(lineItem.getProductId()))
                    .append("quantity", lineItem.getQuantity());
            lineItemCollection.insertOne(newLineItem);
            return true;
        } catch (Exception e) {
            return false;
        }

    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        try {
            Document targetLineItem = lineItemCollection.find(
                    eq("orderId", new ObjectId(purchaseOrderId))).filter(eq("lineNumber", lineNumber)).first();
            if (targetLineItem != null) {
                LineItem lineItem = documentToLineItem(targetLineItem);
                return Optional.of(lineItem);
            }
            return Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }

    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        try {
            List<LineItem> lineItems = new ArrayList<>();
            for (Document document : lineItemCollection.find(eq("orderId", new ObjectId(purchaseOrderId)))) {
                LineItem lineItem = documentToLineItem(document);
                lineItems.add(lineItem);
            }
            return lineItems;
        } catch (Exception e) {
            return new ArrayList<>();
        }

    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        try {
            Document updatedFields = lineItemToDocument(lineItem);
            Document updatedLineItem = new Document("$set", updatedFields);
            UpdateResult result = lineItemCollection.updateOne(
                    and(eq("orderId", new ObjectId(lineItem.getOrderId())),
                            eq("lineNumber", lineItem.getLineNumber())),
                    updatedLineItem);
            return result.getModifiedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        try {
            DeleteResult result = lineItemCollection.deleteOne(
                    and(eq("orderId", new ObjectId(purchaseOrderId)),
                            eq("lineNumber", lineNumber)));
            return result.getDeletedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private LineItem documentToLineItem(Document doc) {
        String orderId = doc.getObjectId("orderId").toString();
        int lineNumber = doc.getInteger("lineNumber");
        String productId = doc.getObjectId("productId").toString();
        int quantity = doc.getInteger("quantity");
        return new LineItem(orderId, lineNumber, productId, quantity);
    }

    private Document lineItemToDocument(LineItem lineItem) {
        return new Document("orderId", new ObjectId(lineItem.getOrderId()))
                .append("lineNumber", lineItem.getLineNumber())
                .append("productId", new ObjectId(lineItem.getProductId()))
                .append("quantity", lineItem.getQuantity());
    }
}
