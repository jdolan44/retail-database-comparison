package edu.scranton.database.interfaces;

import java.util.List;
import java.util.Optional;

import edu.scranton.entity.LineItem;

public interface LineItemDao {

    public boolean addLineItem(LineItem lineItem);

    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber);

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId);

    public boolean updateLineItem(LineItem lineItem);

    public boolean deleteLineItem(String purchaseOrderId, int lineNumber);
}
