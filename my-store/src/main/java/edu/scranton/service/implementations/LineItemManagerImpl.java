package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.service.interfaces.LineItemManager;

import edu.scranton.entity.LineItem;

import edu.scranton.database.Repository;

public class LineItemManagerImpl implements LineItemManager {
    private Repository repository;

    public LineItemManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addLineItem(LineItem lineItem) {
        repository.addLineItem(lineItem);
    }

    @Override
    public LineItem getLineItem(int purchaseOrderId, int lineNumber) {
        return repository.getLineItem(purchaseOrderId, lineNumber);
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(int purchaseOrderId) {
        return repository.getLineItemsForPurchaseOrder(purchaseOrderId);
    }

    @Override
    public void updateLineItem(LineItem lineItem) {
        repository.updateLineItem(lineItem);
    }

    @Override
    public void deleteLineItem(int purchaseOrderId, int lineNumber) {
        repository.deleteLineItem(purchaseOrderId, lineNumber);
    }
}
