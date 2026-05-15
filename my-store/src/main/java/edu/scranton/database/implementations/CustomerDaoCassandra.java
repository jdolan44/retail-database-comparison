package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.datastax.oss.driver.api.core.CqlSession;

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
