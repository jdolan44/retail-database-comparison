package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.database.Repository;
import edu.scranton.entity.LineItem;
import edu.scranton.service.interfaces.LineItemManager;

public class LineItemManagerImpl implements LineItemManager {
    private final Repository repository;

    public LineItemManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        return repository.addLineItem(lineItem);
    }

    @Override
    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        return repository.getLineItem(purchaseOrderId, lineNumber);
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return repository.getLineItemsForPurchaseOrder(purchaseOrderId);
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        return repository.updateLineItem(lineItem);
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        return repository.deleteLineItem(purchaseOrderId, lineNumber);
    }
}
