CREATE KEYSPACE IF NOT EXISTS my_store
WITH replication = {'class': 'SimpleStrategy', 'replication_factor' : 1};
USE my_store;

CREATE TABLE customers (
    id UUID,
    name TEXT,
    address TEXT,
    PRIMARY KEY (id)
);

CREATE TABLE products (
    id UUID,
    name TEXT,
    description TEXT,
    price DECIMAL,
    PRIMARY KEY (id)
);

CREATE TABLE purchase_orders (
    id UUID,
    customer_id UUID,
    customer_name TEXT,
    date TIMESTAMP,
    line_number SMALLINT,
    product_id UUID,
    product_name TEXT,
    product_price DECIMAL,
    product_quantity SMALLINT,
    PRIMARY KEY (id, line_number)
);

CREATE TABLE purchase_orders_by_customer (
    id UUID,
    customer_id UUID,
    customer_name TEXT,
    date TIMESTAMP,
    line_number SMALLINT,
    product_id UUID,
    product_name TEXT,
    product_price DECIMAL,
    product_quantity SMALLINT,
    PRIMARY KEY (customer_id, id)
) WITH CLUSTERING ORDER BY (id ASC);

CREATE TABLE customer_product_order_counts (
    customer_id UUID,
    product_id UUID,
    total_bought INT,
    PRIMARY KEY (product_id, total_bought, customer_id)
) WITH CLUSTERING ORDER BY (total_bought DESC, customer_id ASC);

CREATE TABLE top_purchased_products (
    product_id UUID,
    total_bought BIGINT,
    category TEXT,
    PRIMARY KEY (category, total_bought, product_id)
) WITH CLUSTERING ORDER BY (total_bought DESC, product_id ASC);

CREATE TABLE top_spenders (
    customer_id UUID,
    total_spent DECIMAL,
    region TEXT,
    PRIMARY KEY (region, total_spent, customer_id)
) WITH CLUSTERING ORDER BY (total_spent DESC, customer_id ASC);