package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

public class ProductDaoRedis implements ProductDao {

    private final JedisPool pool;
    private final String PRODUCTS_KEY = "products:";
    private final String ALL_PRODUCTS_KEY = PRODUCTS_KEY + "all";

    public ProductDaoRedis(JedisPool pool) {
        this.pool = pool;
    }

    @Override
    public Optional<Product> addProduct(NewProductData newProductData) {
        try (Jedis jedis = pool.getResource();) {
            String id = UUID.randomUUID().toString();
            Product p = new Product(id, newProductData.name(), newProductData.description(), newProductData.price());
            jedis.hset(PRODUCTS_KEY + id, Map.of(
                "name", p.getName(),
                "description", p.getDescription(), 
                "price", String.valueOf(p.getPrice())
            ));
            jedis.sadd(ALL_PRODUCTS_KEY, id);
            return Optional.of(p);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<Product> getProductById(String id) {
        try (Jedis jedis = pool.getResource();) {
            Map<String, String> fields = jedis.hgetAll(PRODUCTS_KEY + id);
            if (fields.isEmpty()) {
                return Optional.empty();
            }
            return Optional.of(parseProduct(id, fields));
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<Product> getAllProducts() {
        Set<String> productIds;
        List<Product> products = new ArrayList<>();
        try (Jedis jedis = pool.getResource()) {
            productIds = jedis.smembers(ALL_PRODUCTS_KEY);
        } catch (Exception e) {
            return new ArrayList<>();
        }
        for (String productId : productIds) {
            Optional<Product> p = getProductById(productId);
            if (!p.isEmpty()) {
                products.add(p.get());
            }
        } 
        return products;
    }

    @Override
    public boolean updateProduct(Product product) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists(PRODUCTS_KEY + product.getId())) {
                return false;
            }
            jedis.hset(PRODUCTS_KEY + product.getId(), Map.of(
                "name", product.getName(),
                "description", product.getDescription(), 
                "price", String.valueOf(product.getPrice())
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteProduct(String id) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists(PRODUCTS_KEY + id)) {
                return false;
            }
            jedis.del(PRODUCTS_KEY + id);
            jedis.srem(ALL_PRODUCTS_KEY, id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Product parseProduct(String id, Map<String, String> fields) {
        double price = Double.parseDouble(fields.get("price"));
        return new Product(id, 
            fields.get("name"), 
            fields.get("description"), 
            price);
    }
}
