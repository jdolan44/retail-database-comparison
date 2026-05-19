package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewCustomerData;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

public class CustomerDaoRedis implements CustomerDao {

    private final JedisPool pool;

    public CustomerDaoRedis(JedisPool pool) {
        this.pool = pool;
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        try (Jedis jedis = pool.getResource();) {
            String id = UUID.randomUUID().toString();
            Customer c = new Customer(id, newCustomerData.name(), newCustomerData.address());
            jedis.hset("customers:" + id, Map.of(
                    "name", c.getName(),
                    "address", c.getAddress()));
            jedis.sadd("customers:all", id);
            return Optional.of(c);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        try (Jedis jedis = pool.getResource();) {
            Map<String, String> fields = jedis.hgetAll("customers:" + id);
            if (fields.isEmpty()) {
                return Optional.empty();
            }
            return Optional.of(parseCustomer(id, fields));
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        Set<String> custIds;
        List<Customer> customers = new ArrayList<>();
        try (Jedis jedis = pool.getResource()) {
            custIds = jedis.smembers("customers:all");
        } catch (Exception e) {
            return new ArrayList<>();
        }
        for (String custId : custIds) {
            Optional<Customer> c = getCustomerById(custId);
            if (!c.isEmpty()) {
                customers.add(c.get());
            }
        }
        return customers;
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        return false;
    }

    @Override
    public boolean deleteCustomer(String id) {
        return false;
    }

    private Customer parseCustomer(String id, Map<String, String> fields) {
        return new Customer(id, fields.get("name"), fields.get("address"));
    }
}
