package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.Customer;

public interface CustomerManager {

    public boolean addCustomer(Customer customer);

    public Customer getCustomerById(String id);

    public List<Customer> getAllCustomers();

    public boolean updateCustomer(Customer customer);

    public boolean deleteCustomer(String id);
}
