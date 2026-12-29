package edu.scranton.service.implementations;

import java.util.List;
import java.util.Optional;

import edu.scranton.database.Repository;
import edu.scranton.entity.Product;
import edu.scranton.service.interfaces.ProductManager;
import edu.scranton.transfer.NewProductData;

public class ProductManagerImpl implements ProductManager {
    private final Repository repository;

    public ProductManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Product> addProduct(NewProductData newProductData) {
        return repository.addProduct(newProductData);
    }

    @Override
    public Optional<Product> getProductById(String id) {
        return repository.getProductById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return repository.getAllProducts();
    }

    @Override
    public boolean updateProduct(Product product) {
        return repository.updateProduct(product);
    }

    @Override
    public boolean deleteProduct(String id) {
        return repository.deleteProduct(id);
    }
}
