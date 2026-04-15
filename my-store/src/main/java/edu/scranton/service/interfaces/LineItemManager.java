package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.LineItem;

public interface LineItemManager {

    public boolean addLineItem(LineItem lineItem);

    public LineItem getLineItem(String purchaseOrderId, int lineNumber);

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId);

    public boolean updateLineItem(LineItem lineItem);

    public boolean deleteLineItem(String purchaseOrderId, int lineNumber);
}
