package edu.scranton;

import java.util.Scanner;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import com.mongodb.MongoException;
import com.mongodb.MongoSecurityException;
import com.mongodb.MongoTimeoutException;

import edu.scranton.database.Repository;
import edu.scranton.database.implementations.AnalyticsDaoCassandra;
import edu.scranton.database.implementations.CustomerDaoCassandra;
import edu.scranton.database.implementations.LineItemDaoCassandra;
import edu.scranton.database.implementations.ProductDaoCassandra;
import edu.scranton.database.implementations.PurchaseOrderDaoCassandra;
import edu.scranton.service.Service;
import edu.scranton.service.implementations.AnalyticsManagerImpl;
import edu.scranton.service.implementations.CustomerManagerImpl;
import edu.scranton.service.implementations.LineItemManagerImpl;
import edu.scranton.service.implementations.ProductManagerImpl;
import edu.scranton.service.implementations.PurchaseOrderManagerImpl;
import edu.scranton.ui.MainPresenter;

/* updated entrypoint with sample code from mongo docs get started section*/
public class MyStore {
    public static void main(String[] args) {
        System.out.println("\nMyStore Starting...");
        MyStore myStoreDriver = new MyStore();
        myStoreDriver.begin();
    }

    public void begin() {
        /* need to get connection string from mongo browser I think? */
        String uri = "mongodb://admin:password123@localhost:27017";
        String databaseName = "my_store_db";

        try (MongoClient mongoClient = MongoClients.create(uri);
                Scanner scanner = new Scanner(System.in)) {

            MongoDatabase db = mongoClient.getDatabase(databaseName);

            System.out.println("Connecting to database...");

            Repository repo = new Repository(
                    new CustomerDaoCassandra(db),
                    new ProductDaoCassandra(db),
                    new PurchaseOrderDaoCassandra(db),
                    new LineItemDaoCassandra(db),
                    new AnalyticsDaoCassandra(db));

            Service service = new Service(
                    new CustomerManagerImpl(repo),
                    new ProductManagerImpl(repo),
                    new PurchaseOrderManagerImpl(repo),
                    new LineItemManagerImpl(repo),
                    new AnalyticsManagerImpl(repo));

            new MainPresenter(service, scanner).begin();

        } catch (MongoSecurityException mongoSecurityException) {
            System.err.println("Login failed: Check your username/password.");
        } catch (MongoTimeoutException mongoTimeoutException) {
            System.err.println("Could not reach MongoDB. Is it running?");
        } catch (MongoException mongoException) {
            System.err.println("MongoDB error: " + mongoException.getMessage());
        }
    }
}
