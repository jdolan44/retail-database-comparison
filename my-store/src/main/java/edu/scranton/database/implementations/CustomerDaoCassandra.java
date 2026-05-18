package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.Row;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.transfer.NewCustomerData;

public class CustomerDaoCassandra implements CustomerDao {

    private final CqlSession session;

    public CustomerDaoCassandra(CqlSession session) {
        this.session = session;
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        return Optional.empty();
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

    private Customer rowToCustomer(Row r) {
        return new Customer(
                r.getUuid("id").toString(),
                r.getString("name"),
                r.getString("address"));
    }
}
