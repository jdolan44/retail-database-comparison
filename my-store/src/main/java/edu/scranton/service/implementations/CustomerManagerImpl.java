package edu.scranton.service.implementations;

import java.util.List;

import edu.scranton.database.Repository;
import edu.scranton.entity.Customer;
import edu.scranton.service.interfaces.CustomerManager;

public class CustomerManagerImpl implements CustomerManager {
    private final Repository repository;

    public CustomerManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public void addCustomer(Customer customer) {
        repository.addCustomer(customer);
    }

    @Override
    public Customer getCustomerById(String id) {
        return repository.getCustomerById(id);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return repository.getAllCustomers();
    }

    @Override
    public void updateCustomer(Customer customer) {
        repository.updateCustomer(customer);
    }

    @Override
    public void deleteCustomer(String id) {
        repository.deleteCustomer(id);
    }
}
