package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.database.Repository;
import edu.scranton.entity.Product;
import edu.scranton.service.interfaces.ProductManager;

public class ProductManagerImpl implements ProductManager {
    private final Repository repository;

    public ProductManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addProduct(Product product) {
        repository.addProduct(product);
    }

    @Override
    public Product getProductById(String id) {
        return repository.getProductById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return repository.getAllProducts();
    }

    @Override
    public void updateProduct(Product product) {
        repository.updateProduct(product);
    }

    @Override
    public void deleteProduct(String id) {
        repository.deleteProduct(id);
    }
}
