package edu.scranton.database;

import java.util.List;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;

public class Repository {
    private final CustomerDao customerDao;
    private final ProductDao productDao;
    private final PurchaseOrderDao purchaseOrderDao;
    private final LineItemDao lineItemDao;

    public Repository(CustomerDao customerDao, ProductDao productDao, PurchaseOrderDao purchaseOrderDao,
            LineItemDao lineItemDao) {
        this.customerDao = customerDao;
        this.productDao = productDao;
        this.purchaseOrderDao = purchaseOrderDao;
        this.lineItemDao = lineItemDao;
    }

    // Customer methods //
    public void addCustomer(Customer customer) {
        customerDao.addCustomer(customer);
    }

    public Customer getCustomerById(String id) {
        return customerDao.getCustomerById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerDao.getAllCustomers();
    }

    public void updateCustomer(Customer customer) {
        customerDao.updateCustomer(customer);
    }

    public void deleteCustomer(String id) {
        customerDao.deleteCustomer(id);
    }

    // Product methods //
    public void addProduct(Product product) {
        productDao.addProduct(product);
    }

    public Product getProductById(String id) {
        return productDao.getProductById(id);
    }

    public List<Product> getAllProducts() {
        return productDao.getAllProducts();
    }

    public void updateProduct(Product product) {
        productDao.updateProduct(product);
    }

    public void deleteProduct(String id) {
        productDao.deleteProduct(id);
    }

    // PurchaseOrder methods //
    public void addPurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrderDao.addPurchaseOrder(purchaseOrder);
    }

    public PurchaseOrder getPurchaseOrderById(String id) {
        return purchaseOrderDao.getPurchaseOrderById(id);
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderDao.getAllPurchaseOrders();
    }

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return purchaseOrderDao.getPurchaseOrdersByCustomerId(customerId);
    }

    public void updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrderDao.updatePurchaseOrder(purchaseOrder);
    }

    public void deletePurchaseOrder(String id) {
        purchaseOrderDao.deletePurchaseOrder(id);
    }

    // LineItem methods //
    public void addLineItem(LineItem lineItem) {
        lineItemDao.addLineItem(lineItem);
    }

    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        return lineItemDao.getLineItem(purchaseOrderId, lineNumber);
    }

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return lineItemDao.getLineItemsForPurchaseOrder(purchaseOrderId);
    }

    public void updateLineItem(LineItem lineItem) {
        lineItemDao.updateLineItem(lineItem);
    }

    public void deleteLineItem(String purchaseOrderId, int lineNumber) {
        lineItemDao.deleteLineItem(purchaseOrderId, lineNumber);
    }
}
