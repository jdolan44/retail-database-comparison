package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;

public class ProductDaoMongo implements ProductDao {

    private final Driver driver; // TODO

    public ProductDaoMongo(Driver driver) {
        this.driver = driver;
    }

    @Override
    public boolean addProduct(Product product) {
        return false; // TODO
    }

    @Override
    public Product getProductById(String id) {
        return null; // TODO
    }

    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>(); // TODO
    }

    @Override
    public boolean updateProduct(Product product) {
        return false; // TODO
    }

    @Override
    public boolean deleteProduct(String id) {
        return false; // TODO
    }
}
