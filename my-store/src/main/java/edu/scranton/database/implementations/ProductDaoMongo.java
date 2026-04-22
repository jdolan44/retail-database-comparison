package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;

public class ProductDaoMongo implements ProductDao {

    private final MongoDatabase driver;

    public ProductDaoMongo(MongoDatabase driver) {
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
