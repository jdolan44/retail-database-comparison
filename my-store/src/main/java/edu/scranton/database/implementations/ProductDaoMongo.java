package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import static com.mongodb.client.model.Filters.eq;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewProductData;

public class ProductDaoMongo implements ProductDao {

    private final MongoCollection<Document> productCollection;

    public ProductDaoMongo(MongoDatabase driver) {
        this.productCollection = driver.getCollection("products");
    }

    @Override
    public Optional<Product> addProduct(NewProductData newProductData) {
        try {
            Document newProduct = new Document("name", newProductData.name())
                    .append("description", newProductData.description()).append("price", newProductData.price());
            for (Map.Entry<String, String> entry : newProductData.additionalAttributes().entrySet()) {
                newProduct.append(entry.getKey(), entry.getValue());
            }
            productCollection.insertOne(newProduct);
            String productId = newProduct.getObjectId("_id").toString();

            Product product = new Product(productId, newProductData.name(), newProductData.description(),
                    newProductData.price(), newProductData.additionalAttributes());
            return Optional.of(product);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Product> getProductById(String id) {
        try {
            Document targetProduct = productCollection.find(eq("_id", new ObjectId(id))).first();
            if (targetProduct != null) {
                Product product = documentToProduct(targetProduct);
                return Optional.of(product);
            }
            return Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Product> getAllProducts() {
        try {
            List<Product> products = new ArrayList<>();
            for (Document document : productCollection.find()) {
                products.add(documentToProduct(document));
            }
            return products;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean updateProduct(Product product) {
        try {
            Document updatedFields = productToDocument(product);
            Document updatedProduct = new Document("$set", updatedFields);

            UpdateResult result = productCollection.updateOne(
                    eq("_id", new ObjectId(product.getId())),
                    updatedProduct);
            return result.getMatchedCount() > 0;
        } catch (Exception e) {
            return false;
        }

    }

    @Override
    public boolean deleteProduct(String id) {
        try {
            DeleteResult result = productCollection.deleteOne(eq("_id", new ObjectId(id)));
            return result.getDeletedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private Product documentToProduct(Document doc) {
        String id = doc.getObjectId("_id").toString();
        String name = doc.getString("name");
        String description = doc.getString("description");
        double price = Double.parseDouble(doc.get("price").toString());
        
        // additional attributes (all fields except known ones)
        Map<String, String> additionalAttributes = new HashMap<>();
        for (String key : doc.keySet()) {
            if (!key.equals("_id") && !key.equals("name") && !key.equals("description") && !key.equals("price")) {
                Object value = doc.get(key);
                if (value != null) {
                    additionalAttributes.put(key, value.toString());
                }
            }
        }
        
        return new Product(id, name, description, price, additionalAttributes);
    }

    private Document productToDocument(Product product) {
        Document doc = new Document("name", product.getName())
                .append("description", product.getDescription())
                .append("price", product.getPrice());
        
        for (Map.Entry<String, String> entry : product.getAdditionalAttributes().entrySet()) {
            doc.append(entry.getKey(), entry.getValue());
        }
        
        return doc;
    }
}
