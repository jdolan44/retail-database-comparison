package edu.scranton;

import org.neo4j.driver.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        String user = "neo4j";
        String pass = "password123";
        Driver driver = GraphDatabase.driver("bolt://localhost:7687", AuthTokens.basic(user, pass));
    }
}