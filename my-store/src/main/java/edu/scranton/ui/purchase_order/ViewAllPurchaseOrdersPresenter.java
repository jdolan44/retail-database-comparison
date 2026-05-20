package edu.scranton.ui.purchase_order;

import java.util.List;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.PromptDialogs;
import edu.scranton.ui.purchase_order.views.ViewAllPurchaseOrdersView;

public class ViewAllPurchaseOrdersPresenter {
    private final Service service;
    private final ViewAllPurchaseOrdersView viewAllPurchaseOrdersView;

    public ViewAllPurchaseOrdersPresenter(Service service) {
        this.service = service;
        this.viewAllPurchaseOrdersView = new ViewAllPurchaseOrdersView();
    }

    public void begin() {
        PromptDialogs.section("All purchase orders");
        List<PurchaseOrder> orders = service.getAllPurchaseOrders();
        if (orders == null || orders.isEmpty()) {
            System.out.println("(No purchase orders.)");
            return;
        }
        PromptDialogs.subheading("Orders");
        viewAllPurchaseOrdersView.displayRows(service, orders);
    }
}
