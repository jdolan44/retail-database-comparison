package edu.scranton.service.interfaces;

import java.util.List;

import edu.scranton.entity.Customer;

public interface CustomerManager {

    public void addCustomer(Customer customer);

    public Customer getCustomerById(String id);

    public List<Customer> getAllCustomers();

    public void updateCustomer(Customer customer);

    public void deleteCustomer(String id);
}
