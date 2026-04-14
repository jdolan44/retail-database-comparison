package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;

public interface PurchaseOrderManager {

    public void addPurchaseOrder(PurchaseOrder purchaseOrder);

    public PurchaseOrder getPurchaseOrderById(String id);

    public List<PurchaseOrder> getAllPurchaseOrders();

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId);

    public void updatePurchaseOrder(PurchaseOrder purchaseOrder);

    public void deletePurchaseOrder(String id);
}
