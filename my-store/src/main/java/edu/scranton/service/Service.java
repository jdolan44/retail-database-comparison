package edu.scranton.service;

import java.util.List;
import java.util.Optional;

import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.interfaces.AnalyticsManager;
import edu.scranton.service.interfaces.CustomerManager;
import edu.scranton.service.interfaces.LineItemManager;
import edu.scranton.service.interfaces.ProductManager;
import edu.scranton.service.interfaces.PurchaseOrderManager;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.ProductPurchaseCount;

public class Service {
    private final CustomerManager customerManager;
    private final ProductManager productManager;
    private final PurchaseOrderManager purchaseOrderManager;
    private final LineItemManager lineItemManager;
    private final AnalyticsManager analyticsManager;

    public Service(CustomerManager customerManager, ProductManager productManager,
            PurchaseOrderManager purchaseOrderManager, LineItemManager lineItemManager,
            AnalyticsManager analyticsManager) {
        this.customerManager = customerManager;
        this.productManager = productManager;
        this.purchaseOrderManager = purchaseOrderManager;
        this.lineItemManager = lineItemManager;
        this.analyticsManager = analyticsManager;
    }

    // Customer methods
    public boolean addCustomer(Customer customer) {
        return customerManager.addCustomer(customer);
    }

    public Customer getCustomerById(String id) {
        return customerManager.getCustomerById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerManager.getAllCustomers();
    }

    public boolean updateCustomer(Customer customer) {
        return customerManager.updateCustomer(customer);
    }

    public boolean deleteCustomer(String id) {
        return customerManager.deleteCustomer(id);
    }

    // Product methods
    public boolean addProduct(Product product) {
        return productManager.addProduct(product);
    }

    public Product getProductById(String id) {
        return productManager.getProductById(id);
    }

    public List<Product> getAllProducts() {
        return productManager.getAllProducts();
    }

    public boolean updateProduct(Product product) {
        return productManager.updateProduct(product);
    }

    public boolean deleteProduct(String id) {
        return productManager.deleteProduct(id);
    }

    // PurchaseOrder methods
    public boolean addPurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderManager.addPurchaseOrder(purchaseOrder);
    }

    public PurchaseOrder getPurchaseOrderById(String id) {
        return purchaseOrderManager.getPurchaseOrderById(id);
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderManager.getAllPurchaseOrders();
    }

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return purchaseOrderManager.getPurchaseOrdersByCustomerId(customerId);
    }

    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderManager.updatePurchaseOrder(purchaseOrder);
    }

    public boolean deletePurchaseOrder(String id) {
        return purchaseOrderManager.deletePurchaseOrder(id);
    }

    // LineItem methods
    public Optional<LineItem> addLineItemToOrder(String purchaseOrderId, String productId, int quantity) {
        return lineItemManager.addLineItemToOrder(purchaseOrderId, productId, quantity);
    }

    public boolean addLineItem(LineItem lineItem) {
        return lineItemManager.addLineItem(lineItem);
    }

    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        return lineItemManager.getLineItem(purchaseOrderId, lineNumber);
    }

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return lineItemManager.getLineItemsForPurchaseOrder(purchaseOrderId);
    }

    public boolean updateLineItem(LineItem lineItem) {
        return lineItemManager.updateLineItem(lineItem);
    }

    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        return lineItemManager.deleteLineItem(purchaseOrderId, lineNumber);
    }

    // Analytics methods
    public List<CustomerProductOrderCount> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId,
            int minOrders) {
        return analyticsManager.getCustomersWithMinDistinctPurchaseOrdersForProduct(productId, minOrders);
    }

    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        return analyticsManager.getTopPurchasedProducts(topN);
    }

    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        return analyticsManager.getTopSpendingCustomers(topN);
    }
}
