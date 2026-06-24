/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Neo4j Database
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Social Networking implementation using Neo4j database
 */
package main.java.com.learning.java.chapter6;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.neo4j.dbms.api.DatabaseManagementService;
import org.neo4j.dbms.api.DatabaseManagementServiceBuilder;
import org.neo4j.graphdb.GraphDatabaseService;
import org.neo4j.graphdb.Label;
import org.neo4j.graphdb.Node;
import org.neo4j.graphdb.Relationship;
import org.neo4j.graphdb.RelationshipType;
import org.neo4j.graphdb.ResourceIterator;
import org.neo4j.graphdb.Transaction;

public class Neo4jSocialNetworking {

    private static final Path DB_PATH = Paths.get("social-network-neo4j-db");

    public static void main(String[] args) 
    {
    	System.out.println("******** Start embedded Neo4j instance ********");
        DatabaseManagementService managementService = new DatabaseManagementServiceBuilder(DB_PATH).build();
        GraphDatabaseService graphDb = managementService.database("neo4j");
        registerShutdownHook(managementService);
        // Clear DB before each run
        try (Transaction tx = graphDb.beginTx()) {
            tx.execute("MATCH (n) DETACH DELETE n");
            tx.commit();
        }

        try (Transaction tx = graphDb.beginTx()) 
        {
        	System.out.println("[Transaction1:Begins] Create Nodes & Relationships");
        	System.out.println("Start creating User nodes");
            Node ashvika = tx.createNode(Label.label("Person"));
            ashvika.setProperty("name", "Ashvika");

            Node mihika = tx.createNode(Label.label("Person"));
            mihika.setProperty("name", "Mihika");

            Node shreyansh = tx.createNode(Label.label("Person"));
            shreyansh.setProperty("name", "Shreyansh");

            Node meenakshi = tx.createNode(Label.label("Person"));
            meenakshi.setProperty("name", "Meenakshi");

            Node alka = tx.createNode(Label.label("Person"));
            alka.setProperty("name", "Alka");

            Node adhiraj = tx.createNode(Label.label("Person"));
            adhiraj.setProperty("name", "Adhiraj");

            System.out.println("Start creating FRIEND relationships");
            alka.createRelationshipTo(meenakshi, RelationshipType.withName("FRIEND"));
            alka.createRelationshipTo(shreyansh, RelationshipType.withName("FRIEND"));
            alka.createRelationshipTo(ashvika, RelationshipType.withName("FRIEND"));
            meenakshi.createRelationshipTo(mihika, RelationshipType.withName("FRIEND"));
            shreyansh.createRelationshipTo(adhiraj, RelationshipType.withName("FRIEND"));

            tx.commit();
            System.out.println("Created nodes and relationships.");
            System.out.println("[Transaction1:Ends] Create Nodes & Relationships");
        }
 
        // Display all nodes and relationships
        try (Transaction tx = graphDb.beginTx()) 
        {
        	System.out.println("\n[Transaction2:Begins] Display all nodes and relationships b/w them");
            System.out.println("All Nodes:");
            ResourceIterator<Node> nodes = tx.getAllNodes().iterator();
            while (nodes.hasNext()) 
            {
                Node node = nodes.next();
                System.out.print("Node ID: " + node.getId() + " - ");
                for (String key : node.getPropertyKeys()) 
                {
                    System.out.print(key + ": " + node.getProperty(key) + " ");
                }
                System.out.println();
            }

            System.out.println("\nAll Relationships:");
            ResourceIterator<Relationship> relationships = tx.getAllRelationships().iterator();
            while (relationships.hasNext()) 
            {
                Relationship rel = relationships.next();
                Node start = rel.getStartNode();
                Node end = rel.getEndNode();
                System.out.println(
                    start.getProperty("name") + " -" + rel.getType().name() + "-> " + end.getProperty("name")
                );
            }

            tx.commit();
            System.out.println("[Transaction2:Ends] Display all nodes and relationships b/w them");
        }        

        // Query example: Print friends of Alka
        try (Transaction tx = graphDb.beginTx()) 
        {
        	System.out.println("\n[Transaction3:Begins] Query friends of Alka");
            Node alka = tx.findNode(Label.label("Person"), "name", "Alka");
            System.out.println("Alka's direct friends:");
            for (Relationship rel : alka.getRelationships(RelationshipType.withName("FRIEND"))) 
            {
                Node friend = rel.getEndNode();
                System.out.println(" - " + friend.getProperty("name"));
            }
            tx.commit();
            System.out.println("[Transaction3:Ends] Query friends of Alka");
        }
    }

    private static void registerShutdownHook(DatabaseManagementService managementService) 
    {
        Runtime.getRuntime().addShutdownHook(new Thread(managementService::shutdown));
    }
}
