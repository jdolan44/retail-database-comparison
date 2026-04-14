package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.service.interfaces.ProductManager;

import edu.scranton.entity.Product;

import edu.scranton.database.Repository;

public class ProductManagerImpl implements ProductManager {
    private Repository repository;

    public ProductManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addProduct(Product product) {
        repository.addProduct(product);
    }

    @Override
    public Product getProductById(int id) {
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
    public void deleteProduct(int id) {
        repository.deleteProduct(id);
    }
}
