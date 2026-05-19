package edu.scranton;

import java.util.Scanner;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import edu.scranton.database.Repository;
import edu.scranton.database.implementations.AnalyticsDaoRedis;
import edu.scranton.database.implementations.CustomerDaoRedis;
import edu.scranton.database.implementations.ProductDaoRedis;
import edu.scranton.database.implementations.PurchaseOrderDaoRedis;
import edu.scranton.service.Service;
import edu.scranton.service.implementations.AnalyticsManagerImpl;
import edu.scranton.service.implementations.CustomerManagerImpl;
import edu.scranton.service.implementations.LineItemManagerImpl;
import edu.scranton.service.implementations.ProductManagerImpl;
import edu.scranton.service.implementations.PurchaseOrderManagerImpl;
import edu.scranton.ui.MainPresenter;

public class MyStore implements AutoCloseable {
    private static final String host = "localhost";
    private static final int port = 6379;
    private static final String password = "password123";

    private final JedisPool pool;

    public MyStore(String host, int port, String password) {
        this.pool = new JedisPool(host, port);
        try (Jedis jedis = pool.getResource()) {
            jedis.auth(password);
        }
    }

    public static void main(String[] args) {
        System.out.println("\nMyStore Starting...");
        try (MyStore myStore = new MyStore(host, port, password)) {
            myStore.begin();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void close() {
        pool.close();
    }

    public void begin() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Connecting to database...");

            Repository repo = new Repository(
                    new CustomerDaoRedis(pool),
                    new ProductDaoRedis(pool),
                    new PurchaseOrderDaoRedis(pool),
                    new AnalyticsDaoRedis(pool));

            Service service = new Service(
                    new CustomerManagerImpl(repo),
                    new ProductManagerImpl(repo),
                    new PurchaseOrderManagerImpl(repo),
                    new LineItemManagerImpl(repo),
                    new AnalyticsManagerImpl(repo));

            DatabasePopulation populator = new DatabasePopulation(service);
            clearTablesBeforePopulation();
            populator.populate();

            new MainPresenter(service, scanner).begin();
        }
    }

    public void clearTablesBeforePopulation() {
        try (Jedis jedis = pool.getResource()) {
            jedis.flushDB();
        }
    }

}
