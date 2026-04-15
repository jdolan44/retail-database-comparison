package edu.scranton;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Query;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;

import static org.neo4j.driver.Values.parameters;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        String user = "neo4j";
        String pass = "password123";
        Driver driver = GraphDatabase.driver("bolt://localhost:7687", AuthTokens.basic(user, pass));

        createCustomer(driver, 2, "Jon");
        readCustomer(driver, 2);
    }

    public static void createCustomer(Driver driver, int id, String name) {
        try (Session session = driver.session()) {
            session.executeWrite(tx -> {
                Query query = new Query(
                        "CREATE (c:Customer {name: $name, id: $id}) RETURN c.name",
                        parameters("name", name, "id", id));
                Result result = tx.run(query);
                return result.single().get(0).asString();
            });
            System.out.println("Created customer: " + name);
        }
    }

    public static void readCustomer(Driver driver, int id) {
        try (Session session = driver.session()) {
            session.executeRead(tx -> {
                Result result = tx.run("MATCH (c:Customer {id: $id}) RETURN c.name AS name",
                        parameters("id", id));
                if (result.hasNext()) {
                    Record record = result.next();
                    System.out.println(id + "'s name: " +
                            record.get("name").asString());
                } else {
                    System.out.println("Customer not found.");
                }
                return null;
            });
        }
    }
}