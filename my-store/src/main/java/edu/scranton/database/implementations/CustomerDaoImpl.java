package edu.scranton.database.implementations;

import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Query;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import static org.neo4j.driver.Values.parameters;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;

public class CustomerDaoImpl implements CustomerDao {

    private Driver driver;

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
            throw new UnsupportedOperationException("Unimplemented method 'addCustomer'");
        }
    }

    @Override
    public Customer getCustomerById(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCustomerById'");
    }

    @Override
    public List<Customer> getAllCustomers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllCustomers'");
    }

    @Override
    public void updateCustomer(Customer customer) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateCustomer'");
    }

    @Override
    public void deleteCustomer(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteCustomer'");
    }
}
