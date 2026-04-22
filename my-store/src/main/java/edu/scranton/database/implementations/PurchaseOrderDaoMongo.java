package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;

public class PurchaseOrderDaoMongo implements PurchaseOrderDao {

    // TODO DAOs won't need drivers anymore (huh didn't see this until most of my changes... why do you say?)
    private final MongoDatabase driver;


    public PurchaseOrderDaoMongo(MongoDatabase driver) {
        this.driver = driver;
    }

    @Override
    public boolean addPurchaseOrder(PurchaseOrder purchaseOrder) {
        return false; // TODO
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(String id) {
        return null; // TODO
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return new ArrayList<>(); // TODO
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return new ArrayList<>(); // TODO
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return false; // TODO
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        return false; // TODO
    }
}
