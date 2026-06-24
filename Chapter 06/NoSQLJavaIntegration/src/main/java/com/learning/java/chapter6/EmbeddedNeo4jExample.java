/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - NoSQL Java Integration
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package main.java.com.learning.java.chapter6;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.neo4j.dbms.api.DatabaseManagementService;
import org.neo4j.dbms.api.DatabaseManagementServiceBuilder;
import org.neo4j.graphdb.GraphDatabaseService;
import org.neo4j.graphdb.Label;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Transaction;

public class EmbeddedNeo4jExample {

    private static final Path DB_PATH = Paths.get("embedded-neo4j-db");

    public static void main(String[] args) {
        // Start embedded Neo4j instance
        DatabaseManagementService managementService = new DatabaseManagementServiceBuilder(DB_PATH).build();
        GraphDatabaseService graphDb = managementService.database("neo4j");

        // Register shutdown hook to gracefully shutdown Neo4j
        registerShutdownHook(managementService);

        try (Transaction tx = graphDb.beginTx()) 
        {
            // Create a node with label "Person" and a property "name"
           // Node person = graphDb.createNode(Label.label("Person"));
        	Label personLabel = Label.label("Person");
            Node person = tx.createNode(personLabel); // Correct way—attach the label 
            person.setProperty("name", "John Doe");
            System.out.println("Created node with id: " + person.getId());
            tx.commit();
        }

        // Keep app running if needed, else database will shutdown on JVM exit
    }

    private static void registerShutdownHook(DatabaseManagementService managementService) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down Neo4j...");
            managementService.shutdown();
        }));
    }
}

