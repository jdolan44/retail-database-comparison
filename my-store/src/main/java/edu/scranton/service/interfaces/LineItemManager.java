package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.LineItem;

public interface LineItemManager {

    public void addLineItem(LineItem lineItem);

    public LineItem getLineItem(int purchaseOrderId, int lineNumber);

    public List<LineItem> getLineItemsForPurchaseOrder(int purchaseOrderId);

    public void updateLineItem(LineItem lineItem);

    public void deleteLineItem(int purchaseOrderId, int lineNumber);
}
