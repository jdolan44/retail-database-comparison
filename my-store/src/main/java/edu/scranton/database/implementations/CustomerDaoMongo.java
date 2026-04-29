package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import static com.mongodb.client.model.Filters.eq;

import edu.scranton.database.interfaces.CustomerDao;
import edu.scranton.entity.Customer;
import edu.scranton.transfer.NewCustomerData;

public class CustomerDaoMongo implements CustomerDao {

    private final MongoCollection<Document> customerCollection;

    public CustomerDaoMongo(MongoDatabase driver) {
        this.customerCollection = driver.getCollection("customers");
    }

    @Override
    public Optional<Customer> addCustomer(NewCustomerData newCustomerData) {
        try {
            Document newCustomer = new Document("name", newCustomerData.name()).append("address",
                    newCustomerData.address());
            for (Map.Entry<String, String> entry : newCustomerData.additionalAttributes().entrySet()) {
                newCustomer.append(entry.getKey(), entry.getValue());
            }
            customerCollection.insertOne(newCustomer);
            String customerId = newCustomer.getObjectId("_id").toString();

            Customer customer = new Customer(customerId, newCustomerData.name(), newCustomerData.address(),
                    newCustomerData.additionalAttributes());
            return Optional.of(customer);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Customer> getCustomerById(String id) {
        try {
            Document targetCustomer = customerCollection.find(eq("_id", new ObjectId(id))).first();
            if (targetCustomer != null) {
                Customer customer = documentToCustomer(targetCustomer);
                return Optional.of(customer);
            }
            return Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        try {
            List<Customer> customers = new ArrayList<>();
            for (Document document : customerCollection.find()) {
                customers.add(documentToCustomer(document));
            }
            return customers;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        try {
            Document updatedFields = customerToDocument(customer);
            Document updatedCustomer = new Document("$set", updatedFields);

            UpdateResult result = customerCollection.updateOne(
                eq("_id", new ObjectId(customer.getId())),
                updatedCustomer
            );
            return result.getMatchedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteCustomer(String id) {
        try {
            DeleteResult result = customerCollection.deleteOne(eq("_id", new ObjectId(id)));
            return result.getDeletedCount() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private Customer documentToCustomer(Document doc) {
        String id = doc.getObjectId("_id").toString();
        String name = doc.getString("name");
        String address = doc.getString("address");
        
        // additional attributes (all fields except known ones)
        Map<String, String> additionalAttributes = new HashMap<>();
        for (String key : doc.keySet()) {
            if (!key.equals("_id") && !key.equals("name") && !key.equals("address")) {
                Object value = doc.get(key);
                if (value != null) {
                    additionalAttributes.put(key, value.toString());
                }
            }
        }
        
        return new Customer(id, name, address, additionalAttributes);
    }

    private Document customerToDocument(Customer customer) {
        Document doc = new Document("name", customer.getName())
                .append("address", customer.getAddress());
        
        for (Map.Entry<String, String> entry : customer.getAdditionalAttributes().entrySet()) {
            doc.append(entry.getKey(), entry.getValue());
        }
        
        return doc;
    }
}
