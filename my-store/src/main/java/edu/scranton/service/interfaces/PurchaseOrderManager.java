package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;

public interface PurchaseOrderManager {

    public boolean addPurchaseOrder(PurchaseOrder purchaseOrder);

    public PurchaseOrder getPurchaseOrderById(String id);

    public List<PurchaseOrder> getAllPurchaseOrders();

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId);

    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder);

    public boolean deletePurchaseOrder(String id);
}
