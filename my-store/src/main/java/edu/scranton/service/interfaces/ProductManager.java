package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.Product;

public interface ProductManager {

    public boolean addProduct(Product product);

    public Product getProductById(String id);

    public List<Product> getAllProducts();

    public boolean updateProduct(Product product);

    public boolean deleteProduct(String id);
}
