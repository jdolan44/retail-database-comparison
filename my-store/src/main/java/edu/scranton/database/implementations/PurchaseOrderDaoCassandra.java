package edu.scranton.database.implementations;

import java.math.BigDecimal;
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
        UUID orderId = UUID.fromString(purchaseOrder.getId().trim());
        if (getPurchaseOrderById(purchaseOrder.getId()).isEmpty()) {
            return false;
        }

        UUID customerId = UUID.fromString(purchaseOrder.getCustomerId());
        LocalDateTime orderDate = purchaseOrder.getOrderDate();

        session.execute("UPDATE purchase_orders SET date = ? WHERE id = ?", orderId, orderDate);
        session.execute("UPDATE purchase_orders_by_customer SET date = ? WHERE customer_id = ? AND id = ?",
                orderDate, customerId, orderId);
        return true;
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
        UUID orderId = UUID.fromString(lineItem.getOrderId().trim());
        UUID productId = UUID.fromString(lineItem.getProductId().trim());
        short lineNumber = (short) lineItem.getLineNumber();

        Row headerRow = session.execute("SELECT customer_id, customer_name, date "
                + "FROM purchase_orders WHERE id = ? AND line_number = ?",
                orderId, ORDER_HEADER_LINE_NUMBER).one();
        if (headerRow == null) {
            return false;
        }

        Row productRow = session.execute(
                "SELECT name, price FROM products WHERE id = ?",
                productId).one();
        if (productRow == null) {
            return false;
        }

        session.execute(
                "INSERT INTO purchase_orders (id, customer_id, customer_name, "
                        + "date, line_number, product_id, product_name, product_price, product_quantity) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                orderId,
                headerRow.getUuid("customer_id"),
                headerRow.getString("customer_name"),
                headerRow.getInstant("date"),
                lineNumber,
                productId,
                productRow.getString("name"),
                productRow.getBigDecimal("price"),
                (short) lineItem.getQuantity());

        return true;
    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        UUID orderId = UUID.fromString(purchaseOrderId.trim());
        String cql = "SELECT line_number, product_id, product_quantity "
                + "FROM purchase_orders WHERE id = ? AND line_number = ?";

        Row row = session.execute(cql, orderId, (short) lineNumber).one();
        if (row == null) {
            return Optional.empty();
        }

        return Optional.of(rowToLineItem(orderId, row));
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        UUID orderId = UUID.fromString(purchaseOrderId.trim());
        String cql = "SELECT line_number, product_id, product_quantity FROM purchase_orders WHERE id = ?";

        List<LineItem> lineItems = new ArrayList<>();
        for (Row row : session.execute(cql, orderId)) {
            if (row.getShort("line_number") == ORDER_HEADER_LINE_NUMBER) {
                continue;
            }
            lineItems.add(rowToLineItem(orderId, row));
        }

        return lineItems;
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        UUID orderId = UUID.fromString(lineItem.getOrderId());
        short lineNumber = (short) lineItem.getLineNumber();
        if (getLineItem(lineItem.getOrderId(), lineItem.getLineNumber()).isEmpty()) {
            return false;
        }

        session.execute(
                "UPDATE purchase_orders SET product_quantity = ? WHERE id = ? AND line_number = ?",
                (short) lineItem.getQuantity(), orderId, lineNumber);
        return true;
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        UUID orderId = UUID.fromString(purchaseOrderId);
        if (getLineItem(purchaseOrderId, lineNumber).isEmpty()) {
            return false;
        }

        session.execute("DELETE FROM purchase_orders WHERE id = ? AND line_number = ?",
                orderId, (short) lineNumber);
        return true;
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

    private LineItem rowToLineItem(UUID orderId, Row row) {
        return new LineItem(
                orderId.toString(),
                row.getShort("line_number"),
                row.getUuid("product_id").toString(),
                row.getShort("product_quantity"));
    }
}
