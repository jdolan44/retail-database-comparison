package edu.scranton.ui.purchase_order;

import java.util.Collections;
import java.util.List;

import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.purchase_order.views.ViewAllPurchaseOrdersView;

public class ViewAllPurchaseOrdersPresenter {
    private final Service service;
    private final ViewAllPurchaseOrdersView viewAllPurchaseOrdersView;

    public ViewAllPurchaseOrdersPresenter(Service service) {
        this.service = service;
        this.viewAllPurchaseOrdersView = new ViewAllPurchaseOrdersView();
    }

    public void begin() {
        List<PurchaseOrder> orders = service.getAllPurchaseOrders();
        if (orders == null) {
            orders = Collections.emptyList();
        }
        viewAllPurchaseOrdersView.displayPurchaseOrders(orders);
    }
}
