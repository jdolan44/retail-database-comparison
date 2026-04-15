package edu.scranton.service;

import java.util.List;

import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.interfaces.CustomerManager;
import edu.scranton.service.interfaces.LineItemManager;
import edu.scranton.service.interfaces.ProductManager;
import edu.scranton.service.interfaces.PurchaseOrderManager;

public class Service {
    private final CustomerManager customerManager;
    private final ProductManager productManager;
    private final PurchaseOrderManager purchaseOrderManager;
    private final LineItemManager lineItemManager;

    public Service(CustomerManager customerManager, ProductManager productManager,
            PurchaseOrderManager purchaseOrderManager, LineItemManager lineItemManager) {
        this.customerManager = customerManager;
        this.productManager = productManager;
        this.purchaseOrderManager = purchaseOrderManager;
        this.lineItemManager = lineItemManager;
    }

    // Customer methods
    public void addCustomer(Customer customer) {
        customerManager.addCustomer(customer);
    }

    public Customer getCustomerById(String id) {
        return customerManager.getCustomerById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerManager.getAllCustomers();
    }

    public void updateCustomer(Customer customer) {
        customerManager.updateCustomer(customer);
    }

    public void deleteCustomer(String id) {
        customerManager.deleteCustomer(id);
    }

    // Product methods
    public void addProduct(Product product) {
        productManager.addProduct(product);
    }

    public Product getProductById(String id) {
        return productManager.getProductById(id);
    }

    public List<Product> getAllProducts() {
        return productManager.getAllProducts();
    }

    public void updateProduct(Product product) {
        productManager.updateProduct(product);
    }

    public void deleteProduct(String id) {
        productManager.deleteProduct(id);
    }

    // PurchaseOrder methods
    public void addPurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrderManager.addPurchaseOrder(purchaseOrder);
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

    public void updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrderManager.updatePurchaseOrder(purchaseOrder);
    }

    public void deletePurchaseOrder(String id) {
        purchaseOrderManager.deletePurchaseOrder(id);
    }

    // LineItem methods
    public void addLineItem(LineItem lineItem) {
        lineItemManager.addLineItem(lineItem);
    }

    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        return lineItemManager.getLineItem(purchaseOrderId, lineNumber);
    }

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return lineItemManager.getLineItemsForPurchaseOrder(purchaseOrderId);
    }

    public void updateLineItem(LineItem lineItem) {
        lineItemManager.updateLineItem(lineItem);
    }

    public void deleteLineItem(String purchaseOrderId, int lineNumber) {
        lineItemManager.deleteLineItem(purchaseOrderId, lineNumber);
    }
}
