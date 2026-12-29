# My Store with Redis
by Joe Dolan, Emily Gotiangco and Jon Purvis

## Planned Implementation

### Entity Keys

- customers:{customerId} (HASH) — id, name, address (for customer CRUD)
- products:{productId} (HASH) — id, name, description, price, (for product CRUD)
- orders:{orderId} (HASH) — id, customerId, orderDate (for purchase order CRUD)
- orders:{orderId}:items (HASH) — line number, productId, quantity (for line item CRUD)

### Secondary Keys

- customers:all (SET) — customer IDs (for `getAllCustomers`)
- products:all (SET) — product IDs (for `getAllProducts`)
- orders:all (SET) — order IDs (for `getAllPurchaseOrders`)
- customer:{customerId}:orders (SET) — order IDs for that customer (for `getPurchaseOrdersByCustomerId`)

## Anayltic Specific Keys

- product_order_count:{productId} (ZSET) - member: customerId, score: order count (for `getCustomerProductOrderCounts`)
- top_products (ZSET) — member: productId, score: quantity sold (for `getTopPurchasedProducts`)
- top_spenders (ZSET) — member: customerId, score: total spend (for `getTopSpendingCustomers`)
