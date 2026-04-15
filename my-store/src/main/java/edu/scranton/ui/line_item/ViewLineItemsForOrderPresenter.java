package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.line_item.views.ViewLineItemsForOrderView;

public class ViewLineItemsForOrderPresenter {
    private final Service service;
    private final ViewLineItemsForOrderView viewLineItemsForOrderView;

    public ViewLineItemsForOrderPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.viewLineItemsForOrderView = new ViewLineItemsForOrderView(scanner);
    }

    public void begin() {
        String orderId = viewLineItemsForOrderView.getPurchaseOrderId();
        PurchaseOrder purchaseOrder = service.getPurchaseOrderById(orderId);
        if (purchaseOrder == null) {
            viewLineItemsForOrderView.displayMessage("Purchase order with ID " + orderId + " not found.");
            return;
        }
        List<LineItem> lineItems = service.getLineItemsForPurchaseOrder(orderId);
        viewLineItemsForOrderView.displayLineItems(lineItems);
    }
}
