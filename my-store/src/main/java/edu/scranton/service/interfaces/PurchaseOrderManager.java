package edu.scranton.service.interfaces;

import java.util.List;
import java.util.Optional;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewPurchaseOrderData;

public interface PurchaseOrderManager {

    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData);

    public Optional<PurchaseOrder> getPurchaseOrderById(String id);

    public List<PurchaseOrder> getAllPurchaseOrders();

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId);

    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder);

    public boolean deletePurchaseOrder(String id);
}
