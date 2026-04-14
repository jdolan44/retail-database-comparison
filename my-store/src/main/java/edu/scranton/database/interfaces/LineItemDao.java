package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.LineItem;

public interface LineItemDao {

    public void addLineItem(LineItem lineItem);

    public LineItem getLineItem(int purchaseOrderId, int lineNumber);

    public List<LineItem> getLineItemsForPurchaseOrder(int purchaseOrderId);

    public void updateLineItem(LineItem lineItem);

    public void deleteLineItem(int purchaseOrderId, int lineNumber);
}
