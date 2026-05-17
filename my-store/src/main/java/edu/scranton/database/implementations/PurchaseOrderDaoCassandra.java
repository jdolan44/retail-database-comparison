package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.UUID;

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

        Row customerRow = session.execute("SELECT name FROM customers WHERE id = ?", customerId).one();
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
        UUID orderId = UUID.fromString(id.trim());
        String cql = "SELECT customer_id, date FROM purchase_orders WHERE id = ? AND line_number = ?";

        Row headerRow = session.execute(cql, orderId, ORDER_HEADER_LINE_NUMBER).one();
        if (headerRow == null) {
            return Optional.empty();
        }

        return Optional.of(rowToPurchaseOrder(orderId, headerRow));
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        List<PurchaseOrder> purchaseOrders = new ArrayList<>();
        String cql = "SELECT id, customer_id, date, line_number FROM purchase_orders";

        for (Row row : session.execute(cql)) {
            if (row.getShort("line_number") != ORDER_HEADER_LINE_NUMBER) {
                continue;
            }
            purchaseOrders.add(rowToPurchaseOrder(row.getUuid("id"), row));
        }

        return purchaseOrders;
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        UUID customerUuid = UUID.fromString(customerId);
        List<PurchaseOrder> purchaseOrders = new ArrayList<>();
        String cql = "SELECT id, customer_id, date, line_number FROM purchase_orders_by_customer WHERE customer_id = ?";

        for (Row row : session.execute(cql, customerUuid)) {
            if (row.getShort("line_number") != ORDER_HEADER_LINE_NUMBER) {
                continue;
            }
            purchaseOrders.add(rowToPurchaseOrder(row.getUuid("id"), row));
        }

        return purchaseOrders;
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return false;
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        UUID orderId = UUID.fromString(id);
        Optional<PurchaseOrder> existingOrder = getPurchaseOrderById(id);
        if (existingOrder.isEmpty()) {
            return false;
        }

        UUID customerId = UUID.fromString(existingOrder.get().getCustomerId());
        session.execute("DELETE FROM purchase_orders WHERE id = ?", orderId);
        session.execute("DELETE FROM purchase_orders_by_customer WHERE customer_id = ? AND id = ?",
                customerId, orderId);
        return true;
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

    private PurchaseOrder rowToPurchaseOrder(UUID orderId, Row row) {
        LocalDateTime orderDate = row.getInstant("date")
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        return new PurchaseOrder(
                orderId.toString(),
                row.getUuid("customer_id").toString(),
                orderDate);
    }
}
