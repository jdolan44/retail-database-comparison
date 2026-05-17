-- 1. Create the keyspace
CREATE KEYSPACE my_store
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};
USE my_store;

-- 2. Populate customers
uuid jonId = now();
INSERT INTO customers (id, name, address)
VALUES (jonId, 'Jon', 'Carbondale');

uuid josephId = now();
INSERT INTO customers (id, name, address)
VALUES (josephId, 'Joseph', 'Conshohocken');

uuid emiweeId = now();
INSERT INTO customers (id, name, address)
VALUES (emiweeId, 'Emiwee', 'Staten Island');

uuid jaimeId = now();
INSERT INTO customers (id, name, address)
VALUES (jaimeId, 'Jaime', 'El Salvador');

uuid jinlinId = now();
INSERT INTO customers (id, name, address)
VALUES (jinlinId, 'Jinlin', 'China');

uuid everettId = now();
INSERT INTO customers (id, name, address)
VALUES (everettId, 'Everett', 'Old Forge');

uuid willId = now();
INSERT INTO customers (id, name, address)
VALUES (willId, 'Will', 'Bucks County');

uuid aidanId = now();
INSERT INTO customers (id, name, address)
VALUES (aidanId, 'Aidan', 'Lehman');

uuid drBiId = now();
INSERT INTO customers (id, name, address)
VALUES (drBiId, 'Dr. Bi', 'Clarks Summit');

uuid cassieId = now();
INSERT INTO customers (id, name, address)
VALUES (cassieId, 'Cassie', 'Computer World');

-- 3. Populate products
uuid chocolateChipCookiesId = now();
INSERT INTO products (id, name, description, price)
VALUES (chocolateChipCookiesId, 'Chocolate Chip Cookies', 'Jonathon Purvis\' kryptonite.', 5.0);

uuid chikfilaId = now();
INSERT INTO products (id, name, description, price)
VALUES (chikfilaId, 'Chik-Fil-A Nuggets', 'Most likely to make Joseph Dolan late to class.', 8.0);

uuid cheesecakeId = now();
INSERT INTO products (id, name, description, price)
VALUES (cheesecakeId, 'Cheesecake', 'The greatest love of Emily Alexa\'s life.', 10.0);

uuid flaminHotCheetosId = now();
INSERT INTO products (id, name, description, price)
VALUES (flaminHotCheetosId, 'Flamin\' Hot Cheetos', 'You\'re gonna need a glass of milk.', 4.0);

uuid kitKatId = now();
INSERT INTO products (id, name, description, price)
VALUES (kitKatId, 'Kit Kat', 'This one's for you, Jinlin.', 1.0);

uuid drPepperId = now();
INSERT INTO products (id, name, description, price)
VALUES (drPepperId, 'Dr. Pepper', 'The only thing that compsci majors drink.', 2.0);

uuid granteedsPizzaId = now();
INSERT INTO products (id, name, description, price)
VALUES (granteedsPizzaId, 'Granteed\'s Pizza', 'The only thing that compsci majors eat.', 2.0);

uuid picklesId = now();
INSERT INTO products (id, name, description, price)
VALUES (picklesId, 'Pickles', 'Ew.', 6.0);

uuid manningId = now();
INSERT INTO products (id, name, description, price)
VALUES (manningId, 'Manning Ice Cream', 'Everett allegedly milked the cows there.', 3.0);

uuid ninasId = now();
INSERT INTO products (id, name, description, price)
VALUES (ninasId, 'Nina's Wings', 'Don't forget the ranch! Or blue cheese, I guess.', 20.0);

-- 4. Populate purchase orders
timestamp jonOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder1Date, 1, chocolateChipCookiesId, 'Chocolate Chip Cookies', 5.0, 2);

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder1Date, 2, manningId, 'Manning Ice Cream', 3.0, 3);

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder1Date, 3, ninasId, 'Nina's Wings', 20.0, 3);

timestamp jonOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder2Date, 1, chocolateChipCookiesId, 'Chocolate Chip Cookies', 5.0, 2);

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder2Date, 2, manningId, 'Manning Ice Cream', 3.0, 3);

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder2Date, 3, ninasId, 'Nina's Wings', 20.0, 3);

timestamp josephOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), josephId, 'Joseph', josephOrder1Date, 1, chikfilaId, 'Chik-Fil-A Nuggets', 8.0, 5);

timestamp josephOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), josephId, 'Joseph', josephOrder2Date, 1, chikfilaId, 'Chik-Fil-A Nuggets', 8.0, 5);

timestamp emiweeOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), emiweeId, 'Emiwee', emiweeOrder1Date, 1, picklesId, 'Pickles', 6.0, 6);

timestamp emiweeOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), emiweeId, 'Emiwee', emiweeOrder2Date, 1, picklesId, 'Pickles', 6.0, 6);

timestamp jaimeOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jaimeId, 'Jaime', jaimeOrder1Date, 1, Id, 'Manning Ice Cream', 3.0, 6);

timestamp jaimeOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jaimeId, 'Jaime', jaimeOrder2Date, 1, Id, 'Manning Ice Cream', 3.0, 6);

timestamp jinlinOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jinlinId, 'Jinlin', jinlinOrder1Date, 1, kitKatId, 'Kit Kat', 1.0, 100);

timestamp jinlinOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jinlinId, 'Jinlin', jinlinOrder2Date, 1, kitKatId, 'Kit Kat', 1.0, 100);

timestamp everettOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), everettId, 'Everett', everettOrder1Date, 1, manningId, 'Manning Ice Cream', 3.0, 20);

timestamp everettOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), everettId, 'Everett', everettOrder2Date, 1, manningId, 'Manning Ice Cream', 3.0, 20);

timestamp willOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), willId, 'Will', willOrder1Date, 1, drPepperId, 'Dr. Pepper', 2.0, 10);

timestamp willOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), willId, 'Will', willOrder2Date, 1, drPepperId, 'Dr. Pepper', 2.0, 10);

timestamp aidanOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), aidanId, 'Aidan', aidanOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 2);

timestamp aidanOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), aidanId, 'Aidan', aidanOrder2Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 2);

timestamp drBiOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), drBiId, 'Dr. Bi', drBiOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 10);

timestamp drBiOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), drBiId, 'Dr. Bi', drBiOrder2Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 10);

timestamp cassieOrder1Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), cassieId, 'Cassie', cassieOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 5);

timestamp cassieOrder2Date = toTimestamp(now());

INSERT INTO purchase_orders (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), cassieId, 'Cassie', cassieOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 5);

-- 5. Populate purchase orders by customer
INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder1Date, 1, chocolateChipCookiesId, 'Chocolate Chip Cookies', 5.0, 1);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder1Date, 2, manningId, 'Manning Ice Cream', 3.0, 3);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder1Date, 3, ninasId, 'Nina's Wings', 20.0, 3);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder2Date, 1, chocolateChipCookiesId, 'Chocolate Chip Cookies', 5.0, 2);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder2Date, 2, manningId, 'Manning Ice Cream', 3.0, 3);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jonId, 'Jon', jonOrder2Date, 3, ninasId, 'Nina's Wings', 20.0, 3);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), josephId, 'Joseph', josephOrder1Date, 1, chikfilaId, 'Chik-Fil-A Nuggets', 8.0, 5);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), josephId, 'Joseph', josephOrder2Date, 1, chikfilaId, 'Chik-Fil-A Nuggets', 8.0, 5);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), emiweeId, 'Emiwee', emiweeOrder1Date, 1, picklesId, 'Pickles', 6.0, 6);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), emiweeId, 'Emiwee', emiweeOrder2Date, 1, picklesId, 'Pickles', 6.0, 6);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jaimeId, 'Jaime', jaimeOrder1Date, 1, manningId, 'Manning Ice Cream', 3.0, 6);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jaimeId, 'Jaime', jaimeOrder2Date, 1, manningId, 'Manning Ice Cream', 3.0, 6);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jinlinId, 'Jinlin', jinlinOrder1Date, 1, kitKatId, 'Kit Kat', 1.0, 100);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), jinlinId, 'Jinlin', jinlinOrder2Date, 1, kitKatId, 'Kit Kat', 1.0, 100);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), everettId, 'Everett', everettOrder1Date, 1, manningId, 'Manning Ice Cream', 3.0, 20);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), everettId, 'Everett', everettOrder2Date, 1, manningId, 'Manning Ice Cream', 3.0, 20);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), willId, 'Will', willOrder1Date, 1, drPepperId, 'Dr. Pepper', 2.0, 10);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), willId, 'Will', willOrder2Date, 1, drPepperId, 'Dr. Pepper', 2.0, 10);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), aidanId, 'Aidan', aidanOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 2);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), aidanId, 'Aidan', aidanOrder2Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 2);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), drBiId, 'Dr. Bi', drBiOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 10);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), drBiId, 'Dr. Bi', drBiOrder2Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 10);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), cassieId, 'Cassie', cassieOrder1Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 5);

INSERT INTO purchase_orders_by_customer (id, customer_id, customer_name, date, line_number, product_id, product_name, product_price, product_quantity)
VALUES (now(), cassieId, 'Cassie', cassieOrder2Date, 1, granteedsPizzaId, 'Granteed\'s Pizza', 2.0, 5);

-- 6. Populate customer product order counts
INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, chocolateChipCookiesId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, manningId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jonId, ninasId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, chikfilaId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, manningId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (josephId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, picklesId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, manningId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (emiweeId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, manningId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jaimeId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, kitKatId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, manningId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (jinlinId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, manningId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (everettId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, drPepperId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, granteedsPizzaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, manningId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (willId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, drPepperId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, granteedsPizzaId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (drBiId, manningId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, ninasId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, chocolateChipCookiesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, chikfilaId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, cheesecakeId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, flaminHotCheetosId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, kitKatId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, drPepperId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, granteedsPizzaId, 2)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, picklesId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, manningId, 0)

INSERT INTO customer_product_order_counts (customer_id, product_id, total_bought)
VALUES (cassieId, ninasId, 0)

-- 7. Populate top purchased products
INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (chocolateChipCookiesId, 4, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (chikfilaId, 10, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (cheesecakeId, 0, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (flaminHotCheetosId, 0, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (kitKatId, 200, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (drPepperId, 20, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (granteedsPizzaId, 34, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (picklesId, 12, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (manningId, 58, all)

INSERT INTO top_purchased_products (product_id, total_bought, category)
VALUES (ninasId, 6, all)

-- 8. Populate top spenders
INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (jonId, 158, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (josephId, 80, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (emiweeId, 72, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (jaimeId, 36, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (jinlinId, 200, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (everettId, 120, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (willId, 40, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (aidanId, 8, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (drBiId, 40, global)

INSERT INTO top_spenders (customer_id, total_spent, region)
VALUES (cassieId, 20, global)