package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.Product;

public interface ProductManager {

    public void addProduct(Product product);

    public Product getProductById(String id);

    public List<Product> getAllProducts();

    public void updateProduct(Product product);

    public void deleteProduct(String id);
}
