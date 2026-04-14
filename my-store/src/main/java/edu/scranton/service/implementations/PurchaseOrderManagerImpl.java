package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.database.Repository;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.interfaces.PurchaseOrderManager;

public class PurchaseOrderManagerImpl implements PurchaseOrderManager {
    private final Repository repository;

    public PurchaseOrderManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addPurchaseOrder(PurchaseOrder purchaseOrder) {
        repository.addPurchaseOrder(purchaseOrder);
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(String id) {
        return repository.getPurchaseOrderById(id);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repository.getAllPurchaseOrders();
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return repository.getPurchaseOrdersByCustomerId(customerId);
    }

    @Override
    public void updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        repository.updatePurchaseOrder(purchaseOrder);
    }

    @Override
    public void deletePurchaseOrder(String id) {
        repository.deletePurchaseOrder(id);
    }
}
