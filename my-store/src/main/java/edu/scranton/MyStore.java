package edu.scranton;

import java.util.Scanner;

import com.datastax.oss.driver.api.core.CqlSession;
import java.net.InetSocketAddress;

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

public class MyStore {
    public static void main(String[] args) {
        System.out.println("\nMyStore Starting...");
        MyStore myStoreDriver = new MyStore();
        myStoreDriver.begin();
    }

    public void begin() {
        String host = "localhost";
        int port = 9042;
        String datacenter = "datacenter";
        String keyspace = "my_store_keyspace";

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
                    new LineItemDaoCassandra(session),
                    new AnalyticsDaoCassandra(session));

            Service service = new Service(
                    new CustomerManagerImpl(repo),
                    new ProductManagerImpl(repo),
                    new PurchaseOrderManagerImpl(repo),
                    new LineItemManagerImpl(repo),
                    new AnalyticsManagerImpl(repo));

            new MainPresenter(service, scanner).begin();

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
