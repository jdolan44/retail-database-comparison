package edu.scranton.database.implementations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;
import redis.clients.jedis.search.aggr.Row;

public class ProductDaoRedis implements ProductDao {

    public ProductDaoRedis() {

    }

    @Override
    public Optional<Product> addProduct(NewProductData newProductData) {
        return Optional.empty();
    }

    @Override
    public Optional<Product> getProductById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>();
    }

    @Override
    public boolean updateProduct(Product product) {
        return false;
    }

    @Override
    public boolean deleteProduct(String id) {
        return false;
    }
}
