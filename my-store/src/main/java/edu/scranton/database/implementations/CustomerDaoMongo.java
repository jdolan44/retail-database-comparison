package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import org.neo4j.driver.Driver;
import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;

public class CustomerDaoMongo implements CustomerDao {

    private final Driver driver; // TODO

    public CustomerDaoMongo(Driver driver) {
        this.driver = driver;
    }

    @Override
    public boolean addCustomer(Customer customer) {
        return false; // TODO
    }

    @Override
    public Customer getCustomerById(String id) {
        return null; // TODO
    }

    @Override
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(); // TODO
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        return false; // TODO
    }

    @Override
    public boolean deleteCustomer(String id) {
        return false; // TODO
    }
}
