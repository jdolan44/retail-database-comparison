package edu.scranton.database;

import java.util.List;
import java.util.Optional;

import edu.scranton.database.interfaces.AnalyticsDao;
import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.CustomerProductOrderCount;
import edu.scranton.transfer.CustomerSpending;
import edu.scranton.transfer.NewCustomerData;
import edu.scranton.transfer.NewProductData;
import edu.scranton.transfer.NewPurchaseOrderData;
import edu.scranton.transfer.ProductPurchaseCount;

public class Repository {
    private final CustomerDao customerDao;
    private final ProductDao productDao;
    private final PurchaseOrderDao purchaseOrderDao;
    private final LineItemDao lineItemDao;
    private final AnalyticsDao analyticsDao;

    public Repository(CustomerDao customerDao, ProductDao productDao, PurchaseOrderDao purchaseOrderDao,
            LineItemDao lineItemDao, AnalyticsDao analyticsDao) {
        this.customerDao = customerDao;
        this.productDao = productDao;
        this.purchaseOrderDao = purchaseOrderDao;
        this.lineItemDao = lineItemDao;
        this.analyticsDao = analyticsDao;
    }

    // Customer methods
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        return customerDao.addCustomer(newCustomerData);
    }

    public Optional<Customer> getCustomerById(String id) {
        return customerDao.getCustomerById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerDao.getAllCustomers();
    }

    public boolean updateCustomer(Customer customer) {
        return customerDao.updateCustomer(customer);
    }

    public boolean deleteCustomer(String id) {
        return customerDao.deleteCustomer(id);
    }

    // Product methods
    public Optional<Product> addProduct(NewProductData newProductData) {
        return productDao.addProduct(newProductData);
    }

    public Optional<Product> getProductById(String id) {
        return productDao.getProductById(id);
    }

    public List<Product> getAllProducts() {
        return productDao.getAllProducts();
    }

    public boolean updateProduct(Product product) {
        return productDao.updateProduct(product);
    }

    public boolean deleteProduct(String id) {
        return productDao.deleteProduct(id);
    }

    // PurchaseOrder methods
    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData) {
        return purchaseOrderDao.addPurchaseOrder(newPurchaseOrderData);
    }

    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        return purchaseOrderDao.getPurchaseOrderById(id);
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderDao.getAllPurchaseOrders();
    }

    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return purchaseOrderDao.getPurchaseOrdersByCustomerId(customerId);
    }

    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderDao.updatePurchaseOrder(purchaseOrder);
    }

    public boolean deletePurchaseOrder(String id) {
        return purchaseOrderDao.deletePurchaseOrder(id);
    }

    // LineItem methods
    public boolean addLineItem(LineItem lineItem) {
        return lineItemDao.addLineItem(lineItem);
    }

    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        return lineItemDao.getLineItem(purchaseOrderId, lineNumber);
    }

    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return lineItemDao.getLineItemsForPurchaseOrder(purchaseOrderId);
    }

    public boolean updateLineItem(LineItem lineItem) {
        return lineItemDao.updateLineItem(lineItem);
    }

    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        return lineItemDao.deleteLineItem(purchaseOrderId, lineNumber);
    }

    // Analytics methods
    public List<CustomerProductOrderCount> getCustomersWithMinDistinctPurchaseOrdersForProduct(String productId,
            int minOrders) {
        return analyticsDao.getCustomerProductOrderCounts(productId, minOrders);
    }

    public List<ProductPurchaseCount> getTopPurchasedProducts(int topN) {
        return analyticsDao.getTopPurchasedProducts(topN);
    }

    public List<CustomerSpending> getTopSpendingCustomers(int topN) {
        return analyticsDao.getTopSpendingCustomers(topN);
    }
}
