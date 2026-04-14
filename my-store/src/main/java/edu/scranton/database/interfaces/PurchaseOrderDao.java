package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;

public interface PurchaseOrderDao {
    public void addPurchaseOrder(PurchaseOrder purchaseOrder);

    public PurchaseOrder getPurchaseOrderById(int id);

    public List<PurchaseOrder> getAllPurchaseOrders();

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(int customerId);

    public void updatePurchaseOrder(PurchaseOrder purchaseOrder);

    public void deletePurchaseOrder(int id);
}
