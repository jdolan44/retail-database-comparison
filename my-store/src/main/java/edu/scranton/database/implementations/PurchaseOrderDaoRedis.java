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
            if (!jedis.exists("customers:" + newPurchaseOrderData.customerId())) {
                return Optional.empty();
            }

            PurchaseOrder purchaseOrder = new PurchaseOrder(
                    UUID.randomUUID().toString(),
                    newPurchaseOrderData.customerId(),
                    newPurchaseOrderData.orderDate());

            // add to main purchase order hash
            jedis.hset("orders:" + purchaseOrder.getId(), Map.of(
                    "customerId", purchaseOrder.getCustomerId(),
                    "orderDate", purchaseOrder.getOrderDate().toString()));

            // add to all purchase order set
            jedis.sadd("orders:all", purchaseOrder.getId());

            // add to customer orders set
            jedis.sadd("customers:" + newPurchaseOrderData.customerId() + ":orders", purchaseOrder.getId());

            return Optional.of(purchaseOrder);
        }
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        try (Jedis jedis = pool.getResource()) {
            Map<String, String> fields = jedis.hgetAll("orders:" + id);
            System.out.println(fields);
            if (fields.isEmpty()) {
                System.out.println("Fields are empty.");
                return Optional.empty();
            }
            return parsePurchaseOrder(id, fields);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        Set<String> orderIds;
        List<PurchaseOrder> purchaseOrders = new ArrayList<>();
        try (Jedis jedis = pool.getResource()) {
            orderIds = jedis.smembers("orders:all");
        } catch (Exception e) {
            return new ArrayList<>();
        }
        for (String orderId : orderIds) {
            Optional<PurchaseOrder> purchaseOrder = getPurchaseOrderById(orderId);
            purchaseOrders.add(purchaseOrder.get());
        }
        return purchaseOrders;
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        List<PurchaseOrder> purchaseOrders = new ArrayList<>();
        Set<String> orderIds;
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("customers:" + customerId)) {
                return new ArrayList<>();
            }
            orderIds = jedis.smembers("customers:" + customerId + ":orders");
        } catch (Exception e) {
            return new ArrayList<>();
        }
        for (String orderId : orderIds) {
            Optional<PurchaseOrder> purchaseOrder = getPurchaseOrderById(orderId);
            purchaseOrders.add(purchaseOrder.get());
        }
        return purchaseOrders;
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("orders:" + purchaseOrder.getId())) {
                return false;
            }
            jedis.hset("orders:" + purchaseOrder.getId(), "orderDate", purchaseOrder.getOrderDate().toString());
            return true;
        }
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("orders:" + id)) {
                return false;
            }

            String customerId = jedis.hget("orders:" + id, "customerId");
            Map<String, String> itemFields = jedis.hgetAll("orders:" + id + ":items");
            for (Map.Entry<String, String> entry : itemFields.entrySet()) {
                int lineNumber = Integer.parseInt(entry.getKey());
                Optional<LineItem> lineItem = parseLineItem(id, lineNumber, entry.getValue());
                if (!lineItem.isEmpty()) {
                    updateAnalytics(jedis, lineItem.get(), true);
                }
            }

            if (customerId != null) {
                jedis.srem("customers:" + customerId + ":orders", id);
            }
            jedis.del("orders:" + id);
            jedis.del("orders:" + id + ":items");
            jedis.srem("orders:all", id);
            return true;
        }
    }

    // analytics changes needed
    @Override
    public boolean addLineItem(LineItem lineItem) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists("orders:" + lineItem.getOrderId())) {
                return false;
            }

            jedis.hset("orders:" + lineItem.getOrderId() + ":items", Map.of(
                    String.valueOf(lineItem.getLineNumber()),
                    lineItem.getProductId() + "|" + lineItem.getQuantity()));

            // update analytics
            updateAnalytics(jedis, lineItem, false);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        try (Jedis jedis = pool.getResource()) {
            String value = jedis.hget(
                    "orders:" + purchaseOrderId + ":items",
                    String.valueOf(lineNumber));
            if (value == null) {
                return Optional.empty();
            }
            return parseLineItem(purchaseOrderId, lineNumber, value);
        }
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        List<LineItem> lineItems = new ArrayList<>();
        Set<String> lineNumbers;
        try (Jedis jedis = pool.getResource()) {
            lineNumbers = jedis.hkeys("orders:" + purchaseOrderId + ":items");
        } catch (Exception e) {
            return new ArrayList<>();
        }
        for (String lineNumber : lineNumbers) {
            Optional<LineItem> lineItem = getLineItem(purchaseOrderId, Integer.parseInt(lineNumber));
            if (!lineItem.isEmpty()) {
                lineItems.add(lineItem.get());
            }
        }
        return lineItems;
    }

    // analytics changes needed
    @Override
    public boolean updateLineItem(LineItem lineItem) {
        // stupid but makes analytics easier
        return deleteLineItem(lineItem.getOrderId(), lineItem.getLineNumber()) &&
                addLineItem(lineItem);
    }

    // analytics changes needed
    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        LineItem item;
        Optional<LineItem> itemWrapper = getLineItem(purchaseOrderId, lineNumber);
        if (itemWrapper.isEmpty()) {
            return false;
        } else {
            item = itemWrapper.get();
        }

        try (Jedis jedis = pool.getResource()) {
            if (!jedis.hexists("orders:" + purchaseOrderId + ":items", String.valueOf(lineNumber))) {
                return false;
            }

            jedis.hdel("orders:" + purchaseOrderId + ":items", String.valueOf(lineNumber));

            // update analytics
            updateAnalytics(jedis, item, true);

            return true;
        }
    }

    private Optional<PurchaseOrder> parsePurchaseOrder(String id, Map<String, String> fields) {
        String customerId = fields.get("customerId");
        String orderDateValue = fields.get("orderDate");
        if (customerId == null || orderDateValue == null) {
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

    // analytics updates

    private void updateAnalytics(Jedis jedis, LineItem item, boolean decrease) {
        // get customer who placed the order
        String custId = jedis.hget("orders:" + item.getOrderId(), "customerId");

        updateCustomerSpending(jedis, custId, item.getProductId(), item.getQuantity(), decrease);
        updateProdPurchaseCounts(jedis, custId, item.getProductId(), decrease);
        updateTopProducts(jedis, item.getProductId(), item.getQuantity(), decrease);
    }

    private void updateCustomerSpending(Jedis jedis, String custId, String prodId, int quantity, boolean decrease) {
        // get product price
        Map<String, String> fields = jedis.hgetAll("products:" + prodId);
        double spending = Double.parseDouble(fields.get("price"));
        spending *= quantity;
        if (decrease)
            spending *= -1;
        jedis.zincrby("top_spenders", spending, custId);
    }

    private void updateProdPurchaseCounts(Jedis jedis, String custId, String prodId, boolean decrease) {
        int increment = 1;
        if (decrease)
            increment = -1;
        jedis.zincrby("product_order_count:" + prodId, increment, custId);
    }

    private void updateTopProducts(Jedis jedis, String prodId, int quantity, boolean decrease) {
        double increment = quantity;
        if (decrease) {
            increment *= -1;
        }
        jedis.zincrby("top_products", increment, prodId);
    }
}
