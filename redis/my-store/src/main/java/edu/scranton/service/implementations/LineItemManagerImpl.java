package edu.scranton.service.implementations;

import java.util.List;
import java.util.Optional;

import edu.scranton.database.Repository;
import edu.scranton.entity.LineItem;
import edu.scranton.service.interfaces.LineItemManager;

public class LineItemManagerImpl implements LineItemManager {
    private final Repository repository;

    public LineItemManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<LineItem> addLineItemToOrder(String purchaseOrderId, String productId, int quantity) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be null or blank");
        }
        String trimmedProductId = productId.trim();
        if (repository.getProductById(trimmedProductId).isEmpty()) {
            throw new IllegalArgumentException("No product exists with ID: " + trimmedProductId);
        }
        if (orderAlreadyContainsProduct(purchaseOrderId, trimmedProductId)) {
            throw new IllegalArgumentException(
                    "This order already has a line item for that product. Update the existing line's quantity instead.");
        }
        int nextLineNumber = nextLineNumberForOrder(purchaseOrderId);
        LineItem lineItem = new LineItem(purchaseOrderId, nextLineNumber, trimmedProductId, quantity);
        if (repository.addLineItem(lineItem)) {
            return Optional.of(lineItem);
        }
        return Optional.empty();
    }

    private int nextLineNumberForOrder(String purchaseOrderId) {
        List<LineItem> existing = repository.getLineItemsForPurchaseOrder(purchaseOrderId);
        if (existing.isEmpty()) {
            return 1;
        }
        int maxLineNumber = 0;
        for (LineItem existingLineItem : existing) {
            int currentLineNumber = existingLineItem.getLineNumber();
            if (currentLineNumber > maxLineNumber) {
                maxLineNumber = currentLineNumber;
            }
        }
        return maxLineNumber + 1;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        if (repository.getProductById(lineItem.getProductId()).isEmpty()) {
            throw new IllegalArgumentException("No product exists with ID: " + lineItem.getProductId());
        }
        if (orderAlreadyContainsProduct(lineItem.getOrderId(), lineItem.getProductId())) {
            throw new IllegalArgumentException(
                    "This order already has a line item for that product. Update the existing line's quantity instead.");
        }
        return repository.addLineItem(lineItem);
    }

    private boolean orderAlreadyContainsProduct(String purchaseOrderId, String productId) {
        for (LineItem existingLineItem : repository.getLineItemsForPurchaseOrder(purchaseOrderId)) {
            if (productId.equals(existingLineItem.getProductId())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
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
