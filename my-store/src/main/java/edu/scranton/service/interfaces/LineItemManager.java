package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.LineItem;

public interface LineItemManager {

    public void addLineItem(LineItem lineItem);

    public LineItem getLineItem(String purchaseOrderId, int lineNumber);

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId);

    public void updateLineItem(LineItem lineItem);

    public void deleteLineItem(String purchaseOrderId, int lineNumber);
}
