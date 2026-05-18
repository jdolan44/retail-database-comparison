package edu.scranton.database.implementations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.Row;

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
                    productId,
                    newProductData.name(),
                    newProductData.description(),
                    toDecimal(newProductData.price()));
            return Optional.of(new Product(productId.toString(), newProductData.name(), newProductData.description(),
                    newProductData.price()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Product> getProductById(String id) {
        String query = "SELECT id, name, description, price FROM products WHERE id=?";
        try {
            Row result = session.execute(query, UUID.fromString(id)).one();
            Product p = rowToProduct(result);
            return Optional.of(p);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Product> getAllProducts() {
        String query = "SELECT id, name, description, price FROM products";
        try {
            ArrayList<Product> products = new ArrayList<Product>();
            for (Row row : session.execute(query)) {
                products.add(rowToProduct(row));
            }
            return products;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean updateProduct(Product product) {
        String query = "UPDATE products SET name = ?, description = ?, price = ? WHERE id = ?";
        try {
            session.execute(query,
                    product.getName(),
                    product.getDescription(),
                    toDecimal(product.getPrice()),
                    UUID.fromString(product.getId()));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteProduct(String id) {
        String query = "DELETE FROM products WHERE id=?";
        try {
            session.execute(query, UUID.fromString(id));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Product rowToProduct(Row r) {
        return new Product(
                r.getUuid("id").toString(),
                r.getString("name"),
                r.getString("description"),
                r.getBigDecimal("price").doubleValue());
    }

    private static BigDecimal toDecimal(double price) {
        return BigDecimal.valueOf(price);
    }
}
