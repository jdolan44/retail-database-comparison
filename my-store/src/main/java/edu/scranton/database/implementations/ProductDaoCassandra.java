package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.datastax.oss.driver.api.core.CqlSession;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;

public class ProductDaoCassandra implements ProductDao {

    private final CqlSession session;

    public ProductDaoCassandra(CqlSession session) {
        this.session = session;
    }

    @Override
    public Optional<Product> addProduct(NewProductData newProductData) {
        UUID productId = UUID.randomUUID();
        String insertProduct = "INSERT INTO products "
                + "(id, name, description, price) "
                + "VALUES (?, ?, ?, ?)";
        try {
            session.execute(insertProduct,
                    productId, newProductData.name(), newProductData.description(), newProductData.price());
            return Optional.of(new Product(productId.toString(), newProductData.name(), newProductData.description(),
                    newProductData.price()));
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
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
