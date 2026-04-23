package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;

public class ProductDaoMongo implements ProductDao {

    private final MongoDatabase driver;

    public ProductDaoMongo(MongoDatabase driver) {
        this.driver = driver;
    }

    @Override
    public Optional<Product> addProduct(NewProductData newProductData) {
        return Optional.empty(); // TODO
    }

    @Override
    public Optional<Product> getProductById(String id) {
        return Optional.empty(); // TODO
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
