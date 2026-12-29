package edu.scranton.service.interfaces;

import java.util.List;
import java.util.Optional;

import edu.scranton.entity.Customer;
import edu.scranton.transfer.NewCustomerData;

public interface CustomerManager {

    public Optional<Customer> addCustomer(NewCustomerData newCustomerData);

    public Optional<Customer> getCustomerById(String id);

    public List<Customer> getAllCustomers();

    public boolean updateCustomer(Customer customer);

    public boolean deleteCustomer(String id);
}
