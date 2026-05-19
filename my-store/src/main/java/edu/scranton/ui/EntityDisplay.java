package edu.scranton.ui;

import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;

public final class EntityDisplay {

    private EntityDisplay() {
    }

    public static String customer(Customer customer) {
        return customer.getName() + " — " + customer.getAddress();
    }

    public static String product(Product product) {
        return product.getName() + " — $" + String.format("%.2f", product.getPrice());
    }

    public static String purchaseOrderSummary(Service service, PurchaseOrder order) {
        String customerName = service.getCustomerById(order.getCustomerId())
                .map(Customer::getName)
                .orElse("Unknown customer");
        int lineCount = service.getLineItemsForPurchaseOrder(order.getId()).size();
        return order.getOrderDate() + " | " + customerName + " | " + lineCount + " line item(s)";
    }

    public static String purchaseOrderDetail(Service service, PurchaseOrder order) {
        String customerName = service.getCustomerById(order.getCustomerId())
                .map(Customer::getName)
                .orElse("Unknown customer");
        return "Order " + shortId(order.getId()) + " | " + customerName + " | " + order.getOrderDate();
    }

    public static String lineItemSummary(Service service, LineItem lineItem) {
        Product product = service.getProductById(lineItem.getProductId()).orElse(null);
        String productLabel = product != null ? product.getName() : "Unknown product";
        String priceLabel = product != null ? String.format(" @ $%.2f each", product.getPrice()) : "";
        return "Line " + lineItem.getLineNumber() + ": " + productLabel + " × " + lineItem.getQuantity() + priceLabel;
    }

    public static void printPurchaseOrderWithLineItems(Service service, PurchaseOrder order, List<LineItem> lineItems) {
        System.out.println(purchaseOrderDetail(service, order));
        System.out.println("  Line items:");
        if (lineItems == null || lineItems.isEmpty()) {
            System.out.println("    (None.)");
            System.out.println("  Order total: $0.00");
            return;
        }
        double orderTotal = 0;
        for (LineItem lineItem : lineItems) {
            System.out.println("    " + lineItemSummary(service, lineItem));
            orderTotal += lineItemSubtotal(service, lineItem);
        }
        System.out.println("  Order total: $" + String.format("%.2f", orderTotal));
    }

    private static double lineItemSubtotal(Service service, LineItem lineItem) {
        return service.getProductById(lineItem.getProductId())
                .map(product -> product.getPrice() * lineItem.getQuantity())
                .orElse(0.0);
    }

    private static String shortId(String uuid) {
        if (uuid == null || uuid.length() < 8) {
            return uuid;
        }
        return uuid.substring(0, 8) + "…";
    }
}
