package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.service.interfaces.PurchaseOrderManager;

import edu.scranton.entity.PurchaseOrder;

import edu.scranton.database.Repository;

public class PurchaseOrderManagerImpl implements PurchaseOrderManager {
    private Repository repository;

    public PurchaseOrderManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addPurchaseOrder(PurchaseOrder purchaseOrder) {
        repository.addPurchaseOrder(purchaseOrder);
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(int id) {
        return repository.getPurchaseOrderById(id);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repository.getAllPurchaseOrders();
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(int customerId) {
        return repository.getPurchaseOrdersByCustomerId(customerId);
    }

    @Override
    public void updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        repository.updatePurchaseOrder(purchaseOrder);
    }

    @Override
    public void deletePurchaseOrder(int id) {
        repository.deletePurchaseOrder(id);
    }
}
