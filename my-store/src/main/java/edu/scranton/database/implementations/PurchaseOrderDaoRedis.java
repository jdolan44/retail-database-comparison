package edu.scranton.database.implementations;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.LineItem;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewPurchaseOrderData;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

public class PurchaseOrderDaoRedis implements PurchaseOrderDao {

    private final JedisPool pool;

    public PurchaseOrderDaoRedis(JedisPool pool) {
        this.pool = pool;
    }

    @Override
    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("customer:" + newPurchaseOrderData.customerId())) {
                return Optional.empty();
            }

            PurchaseOrder purchaseOrder = new PurchaseOrder(
                    UUID.randomUUID().toString(),
                    newPurchaseOrderData.customerId(),
                    newPurchaseOrderData.orderDate());

            // add to main purchase order hash
            jedis.hset("order:" + purchaseOrder.getId(), Map.of(
                    "customerId", purchaseOrder.getCustomerId(),
                    "orderDate", purchaseOrder.getOrderDate().toString()));

            // add to all purchase order set
            jedis.sadd("orders:all", purchaseOrder.getId());

            // add to customer orders set
            jedis.sadd("customer:" + newPurchaseOrderData.customerId() + ":orders", purchaseOrder.getId());

            return Optional.of(purchaseOrder);
        }
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        try (Jedis jedis = pool.getResource()) {
            Map<String, String> fields = jedis.hgetAll("order:" + id);
            if (fields.isEmpty()) {
                return Optional.empty();
            }
            return parsePurchaseOrder(fields);
        }
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        try (Jedis jedis = pool.getResource()) {
            List<PurchaseOrder> purchaseOrders = new ArrayList<>();
            Set<String> orderIds = jedis.smembers("orders:all");
            for (String orderId : orderIds) {
                Optional<PurchaseOrder> purchaseOrder = getPurchaseOrderById(orderId);
                purchaseOrders.add(purchaseOrder.get());
            }
            return purchaseOrders;
        }
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("customer:" + customerId)) {
                return new ArrayList<>();
            }
            List<PurchaseOrder> purchaseOrders = new ArrayList<>();
            Set<String> orderIds = jedis.smembers("customer:" + customerId + ":orders");
            for (String orderId : orderIds) {
                Optional<PurchaseOrder> purchaseOrder = getPurchaseOrderById(orderId);
                purchaseOrders.add(purchaseOrder.get());
            }
            return purchaseOrders;
        }
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("order:" + purchaseOrder.getId())) {
                return false;
            }
            jedis.hset("order:" + purchaseOrder.getId(), "orderDate", purchaseOrder.getOrderDate().toString());
            return true;
        }
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("order:" + id)) {
                return false;
            }
            jedis.hdel("order:" + id);
            jedis.hdel("order:" + id + ":items");
            jedis.srem("orders:all", id);
            return true;
        }
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("order:" + lineItem.getOrderId())) {
                return false;
            }

            jedis.hset("order:" + lineItem.getOrderId() + ":items", Map.of(
                    String.valueOf(lineItem.getLineNumber()),
                    lineItem.getProductId() + "|" + lineItem.getQuantity()));

            return true;
        }
    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        try (Jedis jedis = pool.getResource()) {
            String value = jedis.hget(
                    "order:" + purchaseOrderId + ":items",
                    String.valueOf(lineNumber));
            if (value == null) {
                return Optional.empty();
            }
            return parseLineItem(purchaseOrderId, lineNumber, value);
        }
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

    private Optional<PurchaseOrder> parsePurchaseOrder(Map<String, String> fields) {
        String id = fields.get("id");
        String customerId = fields.get("customerId");
        String orderDateValue = fields.get("orderDate");
        if (id == null || customerId == null || orderDateValue == null) {
            return Optional.empty();
        }
        try {
            LocalDateTime orderDate = LocalDateTime.parse(orderDateValue);
            return Optional.of(new PurchaseOrder(id, customerId, orderDate));
        } catch (DateTimeParseException exception) {
            return Optional.empty();
        }
    }

    private Optional<LineItem> parseLineItem(String purchaseOrderId, int lineNumber, String value) {
        String productId = value.substring(0, value.indexOf('|'));
        String quantityValue = value.substring(value.indexOf('|') + 1);
        int quantity = Integer.parseInt(quantityValue);
        return Optional.of(new LineItem(purchaseOrderId, lineNumber, productId, quantity));
    }
}
