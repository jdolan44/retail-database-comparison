package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Query;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import static org.neo4j.driver.Values.parameters;
import org.neo4j.driver.types.Node;

import edu.scranton.database.interfaces.ProductDao;
import edu.scranton.entity.Product;

public class ProductDaoImpl implements ProductDao {

    private final Driver driver;

    public ProductDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public boolean addProduct(Product product) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> {
                Query query = new Query(
            "CREATE (p:Product {id: $id, name: $name, description: $description, price: $price}) RETURN p.name",
                    parameters("id", product.getId(), 
                                "name", product.getName(), 
                                "description", product.getDescription(),
                                "price", product.getPrice()
                    )
                );
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created Product: " + product.getName());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for adding Product: " + product.getName());
            return false;
        }
    }

    @Override
    public Product getProductById(String id) {
       try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run("MATCH (p:Product {id: $id}) RETURN p",
                        parameters("id", id));
                if (result.hasNext()) {
                    Record record = result.next();
                    Node node = record.get("p").asNode();
                    String objId = node.get("id").asString();
                    String objName = node.get("name").asString();
                    String objDescription = node.get("description").asString();
                    double objPrice = node.get("price").asDouble();
                    Product product = new Product(objId, objName, objDescription, objPrice);
                    System.out.println("Product with ID " + objId);
                    return product;
                } else {
                    System.out.println("Product not found.");
                    return null;
                }
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding Product: " + id);
            return null;
        }
    }

    @Override
    public List<Product> getAllProducts() {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run("MATCH (p:Product) RETURN p");
                List<Product> allProducts = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node node = record.get("p").asNode();
                    String objId = node.get("id").asString();
                    String objName = node.get("name").asString();
                    String objDescription = node.get("description").asString();
                    double objPrice = node.get("price").asDouble();
                    Product product = new Product(objId, objName, objDescription, objPrice);
                    allProducts.add(product);
                    System.out.println("Product with ID " + node.get("id").asString());
                } 
                System.out.println("End of list.");
                return allProducts;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding all Products.");
            return null;
        }
    }

    @Override
    public boolean updateProduct(Product product) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run(
                "MATCH (p:Product {id: $id}) SET p = {id: $id, name: $newName, description: $newDescription, price: $newPrice}",
                parameters("id", product.getId(),
                            "newName", product.getName(), 
                            "newDescription", product.getDescription(),
                            "newPrice", product.getPrice()
                )
            ).consume());
            System.out.println("Updated Product: " + product.getId());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for update Product: " + product.getId());
            return false;
        }
    }

    @Override
    public boolean deleteProduct(String id) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (p:Product {id: $id}) DETACH DELETE p",
                parameters("id", id)
            ).consume());
            System.out.println("Deleted Product: " + id);
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for delete Product: " + id);
            return false;
        }
    }
}
