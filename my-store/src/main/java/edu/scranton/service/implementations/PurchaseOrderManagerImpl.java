package edu.scranton.service.implementations;

import java.util.List;
import java.util.Optional;

import edu.scranton.database.Repository;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.interfaces.PurchaseOrderManager;
import edu.scranton.transfer.NewPurchaseOrderData;

public class PurchaseOrderManagerImpl implements PurchaseOrderManager {
    private final Repository repository;

    public PurchaseOrderManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData) {
        return repository.addPurchaseOrder(newPurchaseOrderData);
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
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
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return repository.updatePurchaseOrder(purchaseOrder);
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        return repository.deletePurchaseOrder(id);
    }
}
