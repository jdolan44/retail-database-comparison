CREATE KEYSPACE IF NOT EXISTS my_store
WITH replication = {'class': 'SimpleStrategy', 'replication_factor' : 1};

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
    date DATE,
    PRIMARY KEY (id)
);

CREATE TABLE purchase_orders_by_customer (
    id UUID,
    customer_id UUID,
    date DATE,
    PRIMARY KEY (customer_id, id)
) WITH CLUSTERING ORDER BY (id ASC);

// might just want to add date to line_item and remove purchase_orders table (see below)
CREATE TABLE line_item (
    purchase_order_id UUID,
    customer_id UUID,
    line_number SMALLINT,
    product_id UUID,
    quantity SMALLINT,
    PRIMARY KEY (purchase_order_id, line_number)
) WITH CLUSTERING ORDER BY (line_number ASC);

CREATE TABLE customer_product_order_counts (
    customer_id UUID,
    product_id UUID,
    total_bought MEDIUMINT,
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


// Who bought product X more than five times?
SELECT customer_id, total_bought 
FROM customer_product_order_counts 
WHERE product_id = [some_uuid] AND total_bought > 5;

// What are the top 5 commonly purchased products?
SELECT product_id, total_bought 
FROM top_purchased_products 
WHERE category = 'ALL' 
LIMIT 5;

// Who are the top 5 customers who spent the most?
SELECT customer_id, total_spent
FROM top_spenders
WHERE region = 'GLOBAL'
LIMIT 5;

// possible purchase order refactor bc rn we can't join to show all line items from a po
CREATE TABLE purchase_orders (
    id UUID,
    customer_id UUID,
    customer_name TEXT,
    date DATE,
    line_number SMALLINT,
    product_id UUID,
    product_name TEXT,
    product_price DECIMAL,
    product_quantity SMALLINT,
    PRIMARY KEY (id, line_number)
);
