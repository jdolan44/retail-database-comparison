package edu.scranton.ui.purchase_order;

import java.util.List;
import java.util.Scanner;

import edu.scranton.entity.Customer;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.ui.purchase_order.views.ViewPurchaseOrdersByCustomerView;

public class ViewPurchaseOrdersByCustomerPresenter {
    private final Service service;
    private final ViewPurchaseOrdersByCustomerView view;

    public ViewPurchaseOrdersByCustomerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.view = new ViewPurchaseOrdersByCustomerView(scanner);
    }

    public void begin() {
        String customerId = view.getCustomerId();
        Customer customer = service.getCustomerById(customerId);
        if (customer == null) {
            view.displayMessage("Customer with ID " + customerId + " not found.");
            return;
        }
        List<PurchaseOrder> orders = service.getPurchaseOrdersByCustomerId(customerId);
        view.displayPurchaseOrders(customerId, orders);
    }
}
