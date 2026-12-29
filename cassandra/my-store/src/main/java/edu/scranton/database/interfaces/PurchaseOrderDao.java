package edu.scranton.database.interfaces;

import java.util.List;
import java.util.Optional;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewPurchaseOrderData;

public interface PurchaseOrderDao {
    Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData);

    Optional<PurchaseOrder> getPurchaseOrderById(String id);

    List<PurchaseOrder> getAllPurchaseOrders();

    List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId);

    boolean updatePurchaseOrder(PurchaseOrder purchaseOrder);

    boolean deletePurchaseOrder(String id);

    boolean addLineItem(LineItem lineItem);

    Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber);

    List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId);

    boolean updateLineItem(LineItem lineItem);

    boolean deleteLineItem(String purchaseOrderId, int lineNumber);
}
