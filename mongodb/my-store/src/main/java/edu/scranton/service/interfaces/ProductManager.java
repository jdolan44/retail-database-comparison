package edu.scranton.service.interfaces;

import java.util.List;
import java.util.Optional;

import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;

public interface ProductManager {

    public Optional<Product> addProduct(NewProductData newProductData);

    public Optional<Product> getProductById(String id);

    public List<Product> getAllProducts();

    public boolean updateProduct(Product product);

    public boolean deleteProduct(String id);
}
