package edu.scranton.database.implementations;

import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;

public class PurchaseOrderDaoImpl implements PurchaseOrderDao {

    private final Driver driver;

    public PurchaseOrderDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public void addPurchaseOrder(PurchaseOrder purchaseOrder) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addPurchaseOrder'");
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPurchaseOrderById'");
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllPurchaseOrders'");
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(int customerId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPurchaseOrdersByCustomerId'");
    }

    @Override
    public void updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatePurchaseOrder'");
    }

    @Override
    public void deletePurchaseOrder(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletePurchaseOrder'");
    }
}
