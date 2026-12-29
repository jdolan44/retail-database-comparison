package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.Date;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
import java.time.ZoneId;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import static com.mongodb.client.model.Filters.eq;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewPurchaseOrderData;

public class PurchaseOrderDaoMongo implements PurchaseOrderDao {

    private final MongoCollection<Document> purchaseOrderCollection;

    public PurchaseOrderDaoMongo(MongoDatabase driver) {
        this.purchaseOrderCollection = driver.getCollection("purchaseOrders");
    }

    @Override
    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData) {
        try {
            Document newPurchaseOrder = new Document("customerId", new ObjectId(newPurchaseOrderData.customerId()))
                    .append("orderDate", newPurchaseOrderData.orderDate().toString());
            purchaseOrderCollection.insertOne(newPurchaseOrder);
            String purchaseOrderId = newPurchaseOrder.getObjectId("_id").toString();

            PurchaseOrder purchaseOrder = new PurchaseOrder(purchaseOrderId, newPurchaseOrderData.customerId(),
                    newPurchaseOrderData.orderDate());
            return Optional.of(purchaseOrder);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        try {
            Document targetPurchaseOrder = purchaseOrderCollection.find(eq("_id", new ObjectId(id))).first();
            if (targetPurchaseOrder != null) {
                PurchaseOrder purchaseOrder = documentToPurchaseOrder(targetPurchaseOrder);
                return Optional.of(purchaseOrder);
            }
            return Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        try {
            List<PurchaseOrder> purchaseOrders = new ArrayList<>();
            for (Document document : purchaseOrderCollection.find()) {
                purchaseOrders.add(documentToPurchaseOrder(document));
            }
            return purchaseOrders;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        try {
            List<PurchaseOrder> purchaseOrders = new ArrayList<>();
            for (Document document : purchaseOrderCollection.find(eq("customerId", new ObjectId(customerId)))) {
                purchaseOrders.add(documentToPurchaseOrder(document));
            }
            return purchaseOrders;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        try {
            Document updatedFields = purchaseOrderToDocument(purchaseOrder);
            Document updatedPurchaseOrder = new Document("$set", updatedFields);

            UpdateResult result = purchaseOrderCollection.updateOne(
                    eq("_id", new ObjectId(purchaseOrder.getId())),
                    updatedPurchaseOrder);
            return result.getMatchedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        try {
            DeleteResult result = purchaseOrderCollection.deleteOne(eq("_id", new ObjectId(id)));
            return result.getDeletedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private PurchaseOrder documentToPurchaseOrder(Document doc) {
        String id = doc.getObjectId("_id").toString();
        String customerId = doc.getObjectId("customerId").toString();
        LocalDateTime orderDate = readOrderDate(doc.get("orderDate"));
        return new PurchaseOrder(id, customerId, orderDate);
    }

    private Document purchaseOrderToDocument(PurchaseOrder purchaseOrder) {
        return new Document("customerId", new ObjectId(purchaseOrder.getCustomerId()))
                .append("orderDate", purchaseOrder.getOrderDate().toString());
    }

    private LocalDateTime readOrderDate(Object rawOrderDate) {
        if (rawOrderDate instanceof String orderDateString) {
            return LocalDateTime.parse(orderDateString);
        }
        if (rawOrderDate instanceof Date orderDate) {
            return Instant.ofEpochMilli(orderDate.getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
        }
        throw new IllegalArgumentException("Unsupported orderDate value: " + rawOrderDate);
    }
}
