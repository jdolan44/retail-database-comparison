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

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;

public class CustomerDaoImpl implements CustomerDao {

    private final Driver driver;

    public CustomerDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public boolean addCustomer(Customer customer) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> {
                Query query = new Query(
                        "CREATE (c:Customer {id: $id, name: $name, address: $address}) RETURN c.name",
                        parameters("id", customer.getId(),
                                "name", customer.getName(),
                                "address", customer.getAddress()));
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created Customer: " + customer.getName());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for adding Customer: " + customer.getName());
            return false;
        }
    }

    @Override
    public Customer getCustomerById(String id) {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run("MATCH (c:Customer {id: $id}) RETURN c",
                        parameters("id", id));
                if (result.hasNext()) {
                    Record record = result.next();
                    Node node = record.get("c").asNode();
                    String objID = node.get("id").asString();
                    String objName = node.get("name").asString();
                    String objAddress = node.get("address").asString();
                    Customer customer = new Customer(objID, objName, objAddress);
                    System.out.println("Customer with ID " + objID);
                    return customer;
                } else {
                    System.out.println("Customer not found.");
                    return null;
                }
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding Customer: " + id);
            return null;
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        try (Session session = driver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run("MATCH (c:Customer) RETURN c");
                List<Customer> allCustomers = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    Node node = record.get("c").asNode();
                    String objId = node.get("id").asString();
                    String objName = node.get("name").asString();
                    String objAddress = node.get("address").asString();
                    Customer customer = new Customer(objId, objName, objAddress);
                    allCustomers.add(customer);
                    System.out.println("Customer: " + objName + " (" + objId + ")");
                }
                System.out.println("End of list.");
                return allCustomers;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding all Customers.");
            return null;
        }
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        try (Session session = driver.session()) {
            session.executeWrite(
                    tx -> tx.run("MATCH (c:Customer {id: $id}) SET c = {id: $id, name: $newName, address: $newAddress}",
                            parameters("id", customer.getId(),
                                    "newName", customer.getName(),
                                    "newAddress", customer.getAddress()))
                            .consume());
            System.out.println("Updated Customer: " + customer.getId());
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for update Customer: " + customer.getId());
            return false;
        }
    }

    @Override
    public boolean deleteCustomer(String id) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (c:Customer {id: $id}) DETACH DELETE c",
                    parameters("id", id)).consume());
            System.out.println("Deleted Customer: " + id);
            return true;
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for delete Customer: " + id);
            return false;
        }
    }
}
