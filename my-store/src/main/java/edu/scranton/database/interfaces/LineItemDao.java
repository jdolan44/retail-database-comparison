package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.LineItem;

public interface LineItemDao {

    public void addLineItem(LineItem lineItem);

    public LineItem getLineItem(String purchaseOrderId, int lineNumber);

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId);

    public void updateLineItem(LineItem lineItem);

    public void deleteLineItem(String purchaseOrderId, int lineNumber);
}
