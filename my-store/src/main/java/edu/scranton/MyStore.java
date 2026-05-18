package edu.scranton;

import java.net.InetSocketAddress;
import java.util.Scanner;

import com.datastax.oss.driver.api.core.CqlSession;

import edu.scranton.database.Repository;
import edu.scranton.database.implementations.AnalyticsDaoCassandra;
import edu.scranton.database.implementations.CustomerDaoCassandra;
import edu.scranton.database.implementations.ProductDaoCassandra;
import edu.scranton.database.implementations.PurchaseOrderDaoCassandra;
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
        String host = "localhost";
        int port = 9042;
        String datacenter = "datacenter1";
        String keyspace = "my_store";

        try (CqlSession session = CqlSession.builder()
                .addContactPoint(new InetSocketAddress(host, port))
                .withLocalDatacenter(datacenter)
                .withKeyspace(keyspace)
                .build();
                Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connecting to database...");

            Repository repo = new Repository(
                    new CustomerDaoCassandra(session),
                    new ProductDaoCassandra(session),
                    new PurchaseOrderDaoCassandra(session),
                    new AnalyticsDaoCassandra(session));

            Service service = new Service(
                    new CustomerManagerImpl(repo),
                    new ProductManagerImpl(repo),
                    new PurchaseOrderManagerImpl(repo),
                    new LineItemManagerImpl(repo),
                    new AnalyticsManagerImpl(repo));
            
            DatabasePopulation populator = new DatabasePopulation(service);
            clearTablesBeforePopulation(session);
            populator.populate();

            new MainPresenter(service, scanner).begin();

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void clearTablesBeforePopulation(CqlSession session) {
        session.execute("TRUNCATE customer_product_order_counts;");
        session.execute("TRUNCATE top_purchased_products;");
        session.execute("TRUNCATE top_spenders;");
        session.execute("TRUNCATE purchase_orders_by_customer;");
        session.execute("TRUNCATE purchase_orders;");
        session.execute("TRUNCATE products;");
        session.execute("TRUNCATE customers;");
    }

}
