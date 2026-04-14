package edu.scranton.database.interfaces;

import java.util.List;

import edu.scranton.entity.Product;

public interface ProductDao {

    public void addProduct(Product product);

    public Product getProductById(int id);

    public List<Product> getAllProducts();

    public void updateProduct(Product product);

    public void deleteProduct(int id);
}
