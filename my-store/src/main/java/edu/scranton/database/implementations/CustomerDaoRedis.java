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
    private final String CUSTOMERS_KEY = "customers:";
    private final String ALL_CUSTOMERS_KEY = CUSTOMERS_KEY + "all";

    public CustomerDaoRedis(JedisPool pool) {
        this.pool = pool;
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        try (Jedis jedis = pool.getResource();) {
            String id = UUID.randomUUID().toString();
            Customer c = new Customer(id, newCustomerData.name(), newCustomerData.address());
            jedis.hset(CUSTOMERS_KEY + id, Map.of(
                    "name", c.getName(),
                    "address", c.getAddress()));
            jedis.sadd(ALL_CUSTOMERS_KEY, id);
            return Optional.of(c);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        try (Jedis jedis = pool.getResource();) {
            Map<String, String> fields = jedis.hgetAll(CUSTOMERS_KEY + id);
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
            custIds = jedis.smembers(ALL_CUSTOMERS_KEY);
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
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists(CUSTOMERS_KEY + customer.getId())) {
                return false;
            }
            jedis.hset(CUSTOMERS_KEY + customer.getId(), Map.of(
                    "name", customer.getName(),
                    "address", customer.getAddress()));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteCustomer(String id) {
        try (Jedis jedis = pool.getResource()) {
            if (!jedis.exists(CUSTOMERS_KEY + id)) {
                return false;
            }
            jedis.del(CUSTOMERS_KEY + id);
            jedis.srem(ALL_CUSTOMERS_KEY, id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Customer parseCustomer(String id, Map<String, String> fields) {
        return new Customer(id, fields.get("name"), fields.get("address"));
    }
}
