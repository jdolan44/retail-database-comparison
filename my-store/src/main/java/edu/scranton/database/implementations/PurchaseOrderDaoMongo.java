package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;

public class PurchaseOrderDaoMongo implements PurchaseOrderDao {

    private final Driver driver; // TODO DAOs won't need drivers anymore

    public PurchaseOrderDaoMongo(Driver driver) {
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
