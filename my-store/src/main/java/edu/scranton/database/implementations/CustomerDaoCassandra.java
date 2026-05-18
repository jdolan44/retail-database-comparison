package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.Row;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;
import edu.scranton.transfer.NewCustomerData;

public class CustomerDaoCassandra implements CustomerDao {

    private final CqlSession session;

    public CustomerDaoCassandra(CqlSession session) {
        this.session = session;
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        UUID customerId = UUID.randomUUID();
        String insertProduct = "INSERT INTO customers "
                + "(id, name, address) "
                + "VALUES (?, ?, ?)";
        try {
            session.execute(insertProduct,
                    customerId, newCustomerData.name(), newCustomerData.address());
            return Optional.of(new Customer(customerId.toString(), newCustomerData.name(), newCustomerData.address()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        String query = "SELECT id, name, address FROM customers WHERE id=?";
        try {
            Row result = session.execute(query, UUID.fromString(id)).one();
            Customer c = rowToCustomer(result);
            return Optional.of(c);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        String query = "SELECT id, name, address FROM customers";
        try {
            ArrayList<Customer> customers = new ArrayList<>();
            for (Row row : session.execute(query)) {
                customers.add(rowToCustomer(row));
            }
            return customers;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        String query = "UPDATE customers SET name = ?, address = ? WHERE id = ?";
        try {
            session.execute(query,
                    customer.getName(),
                    customer.getAddress(),
                    UUID.fromString(customer.getId()));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteCustomer(String id) {
        String query = "DELETE FROM customers WHERE id=?";
        try {
            session.execute(query, UUID.fromString(id));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Customer rowToCustomer(Row r) {
        return new Customer(
                r.getUuid("id").toString(),
                r.getString("name"),
                r.getString("address"));
    }
}
