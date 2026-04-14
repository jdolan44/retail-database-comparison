package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Query;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import static org.neo4j.driver.Values.parameters;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;

public class CustomerDaoImpl implements CustomerDao {

    private final Driver driver;

    public CustomerDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public void addCustomer(Customer customer) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> {
                Query query = new Query(
                "CREATE (c:Customer {id: $id, name: $name, address: $address}) RETURN c.name",
                    parameters("id", customer.getId(), 
                                                "name", customer.getName(), 
                                                "address", customer.getAddress()
                    )
                );
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created Customer: " + customer.getName());
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for adding Customer: " + customer.getName());
        }
    }

    @Override
    public Customer getCustomerById(String id) {
       try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (c:Customer {id: $id}) RETURN c.name AS name",
                        parameters("id", id));
                if (result.hasNext()) {
                    Record record = result.next();
                    String objID = record.get("id").asString();
                    String objName = record.get("name").asString();
                    String objAddress = record.get("address").asString();
                    Customer customer = new Customer(objID, objName, objAddress);
                    System.out.println("Customer with ID " + record.get("name").asString());
                    return customer;
                } else {
                    System.out.println("Customer not found.");
                    return null;
                }
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding Customer: " + id);
        }
        return null;
    }

    @Override
    public List<Customer> getAllCustomers() {
        try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (c:Customer) RETURN c");
                List<Customer> allCustomers = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    String objID = record.get("id").asString();
                    String objName = record.get("name").asString();
                    String objAddress = record.get("address").asString();
                    Customer customer = new Customer(objID, objName, objAddress);
                    allCustomers.add(customer);
                    System.out.println("Customer with ID " + record.get("name").asString());
                } 
                System.out.println("End of list.");
                return allCustomers;
            });
        } catch (Exception e) {
            System.out.println("FAILED executeRead for finding all Customers.");
        }
        return null;
    }

    @Override
    public void updateCustomer(Customer customer) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (c:Customer {id: $id}) SET c = {name = $newName, address = $newAddress}",
                parameters("id", customer.getId(),
                            "newName", customer.getName(), 
                            "newAddress", customer.getAddress()
                )
            ).consume());
            System.out.println("Updated name and address for: " + customer.getId());
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for update Customer: " + customer.getId());
        }
    }

    @Override
    public void deleteCustomer(String id) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> tx.run("MATCH (c:Customer {id: $id}) DETACH DELETE c",
                parameters("id", id)
            ).consume());
            System.out.println("Deleted Customer: " + id);
        } catch (Exception e) {
            System.out.println("FAILED executeWrite for delete Customer: " + id);
        }
    }
}
