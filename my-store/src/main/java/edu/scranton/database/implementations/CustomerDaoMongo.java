package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;
import edu.scranton.transfer.NewCustomerData;

public class CustomerDaoMongo implements CustomerDao {

    private final MongoDatabase driver;

    public CustomerDaoMongo(MongoDatabase driver) {
        this.driver = driver;
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        return Optional.empty(); // TODO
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
