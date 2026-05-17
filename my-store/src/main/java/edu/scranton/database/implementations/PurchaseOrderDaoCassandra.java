package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.time.LocalDateTime;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.Row;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewPurchaseOrderData;

// 1. addPurchaseOrder / getPurchaseOrderById
// 2. addLineItem / getLineItemsForPurchaseOrder / getLineItem
// 3. updateLineItem / deleteLineItem
// 4. updatePurchaseOrder / deletePurchaseOrder
// 5. getPurchaseOrdersByCustomerId / getAllPurchaseOrders

public class PurchaseOrderDaoCassandra implements PurchaseOrderDao {

    private static final short ORDER_HEADER_LINE_NUMBER = 0;

    private final CqlSession session;

    public PurchaseOrderDaoCassandra(CqlSession session) { 
        this.session = session;
    }

    @Override
    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData) {
        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.fromString(newPurchaseOrderData.customerId());
        LocalDateTime orderDate = newPurchaseOrderData.orderDate();

        Row customerRow = session.execute(
                "SELECT name FROM customers WHERE id = ?",
                customerId).one();
        if (customerRow == null) {
            return Optional.empty();
        }
        String customerName = customerRow.getString("name");

        String insertPurchaseOrder = "INSERT INTO purchase_orders "
                + "(id, customer_id, customer_name, date, line_number) "
                + "VALUES (?, ?, ?, ?, ?)";
        String insertPurchaseOrderByCustomer = "INSERT INTO purchase_orders_by_customer "
                + "(id, customer_id, customer_name, date, line_number) "
                + "VALUES (?, ?, ?, ?, ?)";

        session.execute(insertPurchaseOrder,
                orderId, customerId, customerName, orderDate, ORDER_HEADER_LINE_NUMBER);
        session.execute(insertPurchaseOrderByCustomer,
                orderId, customerId, customerName, orderDate, ORDER_HEADER_LINE_NUMBER);

        return Optional.of(new PurchaseOrder(
                orderId.toString(),
                customerId.toString(),
                newPurchaseOrderData.orderDate()));
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        return Optional.empty();
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return new ArrayList<>();

    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return new ArrayList<>();
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return false;
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        return false;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        return false;
    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        return Optional.empty();
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return new ArrayList<>();
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        return false;
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        return false;
    }
}
