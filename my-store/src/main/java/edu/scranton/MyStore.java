package edu.scranton;

import java.util.Scanner;

import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.HostAndPort;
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

public class MyStore {
    private static final String host = "localhost";
    private static final int port = 6379;
    private static final String password = "password123";

    public static void main(String[] args) {
        System.out.println("\nMyStore Starting...");
        MyStore myStoreDriver = new MyStore();
        myStoreDriver.begin();
    }

    public void begin() {
        JedisPool pool = new JedisPool(host, port);

        try (Jedis jedis = pool.getResource();
                Scanner scanner = new Scanner(System.in)) {

            jedis.auth(password);
            System.out.println("Connecting to database...");

            Repository repo = new Repository(
                    new CustomerDaoRedis(jedis),
                    new ProductDaoRedis(jedis),
                    new PurchaseOrderDaoRedis(jedis),
                    new AnalyticsDaoRedis(jedis));

            Service service = new Service(
                    new CustomerManagerImpl(repo),
                    new ProductManagerImpl(repo),
                    new PurchaseOrderManagerImpl(repo),
                    new LineItemManagerImpl(repo),
                    new AnalyticsManagerImpl(repo));

            DatabasePopulation populator = new DatabasePopulation(service);
            clearTablesBeforePopulation(jedis);
            populator.populate();

            new MainPresenter(service, scanner).begin();

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void clearTablesBeforePopulation(Jedis jedis) {
        jedis.flushDB();
    }

}
