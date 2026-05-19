package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;
import edu.scranton.transfer.NewCustomerData;
import redis.clients.jedis.Jedis;

public class CustomerDaoRedis implements CustomerDao {

    private final Jedis jedis;

    public CustomerDaoRedis(Jedis jedis) {
        this.jedis = jedis;
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        return Optional.empty();
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Customer> getAllCustomers() {
        return new ArrayList<>();
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        return false;
    }

    @Override
    public boolean deleteCustomer(String id) {
        return false;
    }
}
