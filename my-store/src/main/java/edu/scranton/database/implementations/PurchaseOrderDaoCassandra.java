package edu.scranton.database.implementations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.Instant;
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
    private static final String TOP_PRODUCTS_CATEGORY = "all";
    private static final String TOP_SPENDERS_REGION = "global";

    private final CqlSession session;

    public PurchaseOrderDaoCassandra(CqlSession session) {
        this.session = session;
    }

    private record LineItemAnalyticsSnapshot(
            UUID customerId,
            UUID productId,
            int quantity,
            BigDecimal unitPrice) {

        BigDecimal lineTotal() {
            return unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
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

        Instant orderInstant = toInstant(orderDate);
        session.execute(insertPurchaseOrder,
                orderId, customerId, customerName, orderInstant, ORDER_HEADER_LINE_NUMBER);
        session.execute(insertPurchaseOrderByCustomer,
                orderId, customerId, customerName, orderInstant, ORDER_HEADER_LINE_NUMBER);

        return Optional.of(new PurchaseOrder(
                orderId.toString(),
                customerId.toString(),
                newPurchaseOrderData.orderDate()));
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        UUID orderId = UUID.fromString(id);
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
        UUID orderId = UUID.fromString(purchaseOrder.getId());
        if (getPurchaseOrderById(purchaseOrder.getId()).isEmpty()) {
            return false;
        }

        UUID customerId = UUID.fromString(purchaseOrder.getCustomerId());
        LocalDateTime orderDate = purchaseOrder.getOrderDate();

        Instant orderInstant = toInstant(orderDate);
        session.execute("UPDATE purchase_orders SET date = ? WHERE id = ?", orderInstant, orderId);
        session.execute("UPDATE purchase_orders_by_customer SET date = ? WHERE customer_id = ? AND id = ?",
                orderInstant, customerId, orderId);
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
        revertAnalyticsForAllLineItemsOnOrder(orderId, customerId);
        session.execute("DELETE FROM purchase_orders WHERE id = ?", orderId);
        session.execute("DELETE FROM purchase_orders_by_customer WHERE customer_id = ? AND id = ?",
                customerId, orderId);
        return true;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        UUID orderId = UUID.fromString(lineItem.getOrderId());
        UUID productId = UUID.fromString(lineItem.getProductId());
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

        UUID customerId = headerRow.getUuid("customer_id");
        BigDecimal unitPrice = productRow.getBigDecimal("price");

        session.execute(
                "INSERT INTO purchase_orders (id, customer_id, customer_name, "
                        + "date, line_number, product_id, product_name, product_price, product_quantity) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                orderId,
                customerId,
                headerRow.getString("customer_name"),
                headerRow.getInstant("date"),
                lineNumber,
                productId,
                productRow.getString("name"),
                unitPrice,
                (short) lineItem.getQuantity());

        recordLineItemAdded(customerId, productId, unitPrice, lineItem.getQuantity());
        return true;
    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        if (lineNumber == ORDER_HEADER_LINE_NUMBER) {
            return Optional.empty();
        }
        UUID orderId = UUID.fromString(purchaseOrderId);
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
        UUID orderId = UUID.fromString(purchaseOrderId);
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
        // need to save what quantity was previously on the line to compare with new
        // value
        Optional<LineItemAnalyticsSnapshot> snapshot = getLineItemAnalyticsSnapshot(orderId, lineNumber);
        if (snapshot.isEmpty()) {
            return false;
        }

        // if quantity is changed, need to adjust that customers total spent
        int quantityDelta = lineItem.getQuantity() - snapshot.get().quantity();
        if (quantityDelta != 0) {
            BigDecimal spendDelta = snapshot.get().unitPrice().multiply(BigDecimal.valueOf(quantityDelta));
            adjustCustomerTotalSpent(snapshot.get().customerId(), spendDelta);
        }

        session.execute(
                "UPDATE purchase_orders SET product_quantity = ? WHERE id = ? AND line_number = ?",
                (short) lineItem.getQuantity(), orderId, lineNumber);
        return true;
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        UUID orderId = UUID.fromString(purchaseOrderId);
        short lineNumberShort = (short) lineNumber;
        Optional<LineItemAnalyticsSnapshot> snapshot = getLineItemAnalyticsSnapshot(orderId, lineNumberShort);
        if (snapshot.isEmpty()) {
            return false;
        }

        recordLineItemRemoved(snapshot.get());
        session.execute("DELETE FROM purchase_orders WHERE id = ? AND line_number = ?",
                orderId, lineNumberShort);
        return true;
    }

    private Instant toInstant(LocalDateTime localDateTime) {
        return localDateTime.atZone(ZoneId.systemDefault()).toInstant();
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

    private void recordLineItemAdded(
            UUID customerId,
            UUID productId,
            BigDecimal unitPrice,
            int quantity) {
        incrementDistinctOrderCountForCustomerProduct(productId, customerId);
        incrementProductTotalBought(productId);
        adjustCustomerTotalSpent(customerId, unitPrice.multiply(BigDecimal.valueOf(quantity)));
    }

    private void recordLineItemRemoved(LineItemAnalyticsSnapshot snapshot) {
        decrementDistinctOrderCountForCustomerProduct(snapshot.productId(), snapshot.customerId());
        decrementProductTotalBought(snapshot.productId());
        adjustCustomerTotalSpent(snapshot.customerId(), snapshot.lineTotal().negate());
    }

    private void revertAnalyticsForAllLineItemsOnOrder(UUID orderId, UUID customerId) {
        String cql = "SELECT line_number, product_id, product_price, product_quantity "
                + "FROM purchase_orders WHERE id = ?";
        for (Row row : session.execute(cql, orderId)) {
            short lineNumber = row.getShort("line_number");
            if (lineNumber == ORDER_HEADER_LINE_NUMBER) {
                continue;
            }
            LineItemAnalyticsSnapshot snapshot = new LineItemAnalyticsSnapshot(
                    customerId,
                    row.getUuid("product_id"),
                    row.getShort("product_quantity"),
                    row.getBigDecimal("product_price"));
            recordLineItemRemoved(snapshot);
        }
    }

    private Optional<LineItemAnalyticsSnapshot> getLineItemAnalyticsSnapshot(UUID orderId, short lineNumber) {
        if (lineNumber == ORDER_HEADER_LINE_NUMBER) {
            return Optional.empty();
        }

        Row lineRow = session.execute("SELECT product_id, product_price, product_quantity "
                + "FROM purchase_orders WHERE id = ? AND line_number = ?",
                orderId, lineNumber).one();
        if (lineRow == null) {
            return Optional.empty();
        }

        Row headerRow = session.execute(
                "SELECT customer_id FROM purchase_orders WHERE id = ? AND line_number = ?",
                orderId, ORDER_HEADER_LINE_NUMBER).one();
        if (headerRow == null) {
            return Optional.empty();
        }

        return Optional.of(new LineItemAnalyticsSnapshot(
                headerRow.getUuid("customer_id"),
                lineRow.getUuid("product_id"),
                lineRow.getShort("product_quantity"),
                lineRow.getBigDecimal("product_price")));
    }

    private int getDistinctOrderCountForCustomerProduct(UUID productId, UUID customerId) {
        String cql = "SELECT customer_id, total_bought FROM customer_product_order_counts WHERE product_id = ?";
        for (Row row : session.execute(cql, productId)) {
            if (customerId.equals(row.getUuid("customer_id"))) {
                return row.getInt("total_bought");
            }
        }
        return 0;
    }

    private void incrementDistinctOrderCountForCustomerProduct(UUID productId, UUID customerId) {
        int previousCount = getDistinctOrderCountForCustomerProduct(productId, customerId);
        replaceDistinctOrderCountForCustomerProduct(productId, customerId, previousCount + 1);
    }

    private void decrementDistinctOrderCountForCustomerProduct(UUID productId, UUID customerId) {
        int previousCount = getDistinctOrderCountForCustomerProduct(productId, customerId);
        replaceDistinctOrderCountForCustomerProduct(productId, customerId, previousCount - 1);
    }

    private void replaceDistinctOrderCountForCustomerProduct(UUID productId, UUID customerId, int newCount) {
        int oldCount = getDistinctOrderCountForCustomerProduct(productId, customerId);
        session.execute(
                "DELETE FROM customer_product_order_counts "
                        + "WHERE product_id = ? AND total_bought = ? AND customer_id = ?",
                productId, oldCount, customerId);
        session.execute(
                "INSERT INTO customer_product_order_counts (product_id, total_bought, customer_id) "
                        + "VALUES (?, ?, ?)",
                productId, newCount, customerId);
    }

    private long getTotalBoughtForProduct(UUID productId) {
        String cql = "SELECT product_id, total_bought FROM top_purchased_products WHERE category = ?";
        for (Row row : session.execute(cql, TOP_PRODUCTS_CATEGORY)) {
            if (productId.equals(row.getUuid("product_id"))) {
                return row.getLong("total_bought");
            }
        }
        return 0L;
    }

    private void incrementProductTotalBought(UUID productId) {
        long previousCount = getTotalBoughtForProduct(productId);
        replaceProductTotalBought(productId, previousCount + 1L);
    }

    private void decrementProductTotalBought(UUID productId) {
        long previousCount = getTotalBoughtForProduct(productId);
        replaceProductTotalBought(productId, previousCount - 1L);
    }

    private void replaceProductTotalBought(UUID productId, long newCount) {
        long oldCount = getTotalBoughtForProduct(productId);
        session.execute(
                "DELETE FROM top_purchased_products "
                        + "WHERE category = ? AND total_bought = ? AND product_id = ?",
                TOP_PRODUCTS_CATEGORY, oldCount, productId);
        session.execute(
                "INSERT INTO top_purchased_products (category, total_bought, product_id) VALUES (?, ?, ?)",
                TOP_PRODUCTS_CATEGORY, newCount, productId);
    }

    private BigDecimal getTotalSpentForCustomer(UUID customerId) {
        String cql = "SELECT customer_id, total_spent FROM top_spenders WHERE region = ?";
        for (Row row : session.execute(cql, TOP_SPENDERS_REGION)) {
            if (customerId.equals(row.getUuid("customer_id"))) {
                return row.getBigDecimal("total_spent");
            }
        }
        return BigDecimal.ZERO;
    }

    private void adjustCustomerTotalSpent(UUID customerId, BigDecimal delta) {
        BigDecimal previousTotal = getTotalSpentForCustomer(customerId);
        replaceCustomerTotalSpent(customerId, previousTotal.add(delta));
    }

    private void replaceCustomerTotalSpent(UUID customerId, BigDecimal newTotal) {
        BigDecimal oldTotal = getTotalSpentForCustomer(customerId);
        session.execute(
                "DELETE FROM top_spenders WHERE region = ? AND total_spent = ? AND customer_id = ?",
                TOP_SPENDERS_REGION, oldTotal, customerId);
        session.execute(
                "INSERT INTO top_spenders (region, total_spent, customer_id) VALUES (?, ?, ?)",
                TOP_SPENDERS_REGION, newTotal, customerId);
    }
}
