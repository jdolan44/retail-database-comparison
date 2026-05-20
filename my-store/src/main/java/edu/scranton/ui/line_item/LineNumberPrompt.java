package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.NumberedCatalogPrompt;
import edu.scranton.ui.PromptDialogs;

public final class LineNumberPrompt {

    private LineNumberPrompt() {
    }

    public static Optional<Integer> readExistingLineNumber(Service service, Scanner scanner, String purchaseOrderId) {
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(purchaseOrderId);
        PromptDialogs.subheading("Line items on this order");
        Optional<LineItem> selectedLineItem = NumberedCatalogPrompt.readChoice(
                scanner,
                lineItems,
                lineItem -> EntityDisplay.lineItemSummary(service, lineItem),
                "(No line items on this order.)",
                "Line item number");
        return selectedLineItem.map(LineItem::getLineNumber);
    }
}
