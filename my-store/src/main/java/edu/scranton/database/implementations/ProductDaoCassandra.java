package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;

public class ProductDaoCassandra implements ProductDao {

    public ProductDaoCassandra(MongoDatabase driver) {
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
