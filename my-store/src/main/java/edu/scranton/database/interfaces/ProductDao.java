package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.Product;

public interface ProductDao {

    public boolean addProduct(Product product);

    public Product getProductById(String id);

    public List<Product> getAllProducts();

    public boolean updateProduct(Product product);

    public boolean deleteProduct(String id);
}
