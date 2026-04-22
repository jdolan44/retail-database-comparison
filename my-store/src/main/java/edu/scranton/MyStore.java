package edu.scranton;

import java.util.Scanner;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.exceptions.AuthenticationException;
import org.neo4j.driver.exceptions.Neo4jException;
import org.neo4j.driver.exceptions.ServiceUnavailableException;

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

public class MyStore {
    public static void main(String[] args) {
        System.out.println("\nMyStore Starting...");
        MyStore myStoreDriver = new MyStore();
        myStoreDriver.begin();
    }

    public void begin() {
        String url = "bolt://localhost:7687";
        String user = "neo4j";
        String password = "password123";

        try (Driver db = GraphDatabase.driver(url, AuthTokens.basic(user, password));
                Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connecting to database...");
            db.verifyConnectivity();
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

        } catch (AuthenticationException e) {
            System.err.println("Login failed: Check your username/password.");
        } catch (ServiceUnavailableException e) {
            System.err.println("Could not reach Neo4j. Is it running?");
        } catch (Neo4jException e) {
            System.err.println("Graph error: " + e.getMessage());
        }
    }
}
