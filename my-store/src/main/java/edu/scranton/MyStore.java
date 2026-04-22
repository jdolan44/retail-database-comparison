package edu.scranton;

import java.util.Scanner;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import edu.scranton.database.Repository;
import edu.scranton.database.implementations.AnalyticsDaoMongo;
import edu.scranton.database.implementations.CustomerDaoMongo;
import edu.scranton.database.implementations.LineItemDaoMongo;
import edu.scranton.database.implementations.ProductDaoMongo;
import edu.scranton.database.implementations.PurchaseOrderDaoMongo;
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
        String uri = "";
        String user = "";
        String password = "";
        String databaseName = "";

        try (MongoClient mongoClient = MongoClients.create(uri); 
            Scanner scanner = new Scanner(System.in)) {

            MongoDatabase db = mongoClient.getDatabase(databaseName);

            System.out.println("Connecting to database...");
            mongoDatabase.runCommand(new Document("ping", 1));
            System.out.println("Database connection verified.");

            Repository repo = new Repository(
                    new CustomerDaoMongo(db),
                    new ProductDaoMongo(db),
                    new PurchaseOrderDaoMongo(db),
                    new LineItemDaoMongo(db),
                    new AnalyticsDaoMongo(db));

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
