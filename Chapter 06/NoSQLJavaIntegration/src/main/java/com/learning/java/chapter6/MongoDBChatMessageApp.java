/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - NoSQL Java Integration
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package main.java.com.learning.java.chapter6;

import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

import de.flapdoodle.embed.mongo.MongodExecutable;
import de.flapdoodle.embed.mongo.MongodProcess;
import de.flapdoodle.embed.mongo.MongodStarter;
import de.flapdoodle.embed.mongo.config.MongodConfig;
import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.mongo.distribution.Version;
import de.flapdoodle.embed.process.runtime.Network;

public class MongoDBChatMessageApp {

    public static void main(String[] args) throws IOException {
        int port = 27017;
        MongodStarter starter = MongodStarter.getDefaultInstance();
        MongodExecutable mongodExecutable = starter.prepare(
            MongodConfig.builder()
                .version(Version.Main.PRODUCTION)
                .net(new Net(port, Network.localhostIsIPv6()))
                .build()
        );
        MongodProcess mongod = mongodExecutable.start();

        try (MongoClient mongoClient = MongoClients.create("mongodb://localhost:" + port)) 
        {
            MongoDatabase database = mongoClient.getDatabase("ChatApp");
            MongoCollection<Document> messages = database.getCollection("messages");

            messages.drop(); // Clean slate
            insertSampleMessages(messages);

            System.out.println("\n Messages sent by user1:");
            messages.find(Filters.eq("senderId", "user1"))
                    .forEach((Document doc) -> System.out.println(doc.toJson()));

            System.out.println("\nLast 4 messages between user1 and user2:");
            messages.find(Filters.or(
                        Filters.and(Filters.eq("senderId", "user1"), Filters.eq("receiverId", "user2")),
                        Filters.and(Filters.eq("senderId", "user2"), Filters.eq("receiverId", "user1"))
                    ))
                    .sort(new Document("timestamp", -1))
                    .limit(10)
                    .forEach((Document doc) -> System.out.println(doc.toJson()));

            Document message = messages.find(Filters.eq("messageText", "Hi Gaurav!")).first();
            if (message != null) 
            {
                ObjectId id = message.getObjectId("_id");
                messages.updateOne(Filters.eq("_id", id),
                        Updates.pushEach("reactions", Arrays.asList("👍", "😂")));
                System.out.println("\n✨ Updated message with reactions:");
                System.out.println(messages.find(Filters.eq("_id", id)).first().toJson());
            }

            System.out.println("\nUnread messages for user2:");
            messages.find(Filters.and(
                    Filters.eq("receiverId", "user2"),
                    Filters.eq("status", "SENT")
            )).forEach((Document doc) -> System.out.println(doc.toJson()));
        } finally {
            mongod.stop();
            mongodExecutable.stop();
            System.out.println("\n🛑 Embedded MongoDB stopped.");
        }
    }

    private static void insertSampleMessages(MongoCollection<Document> collection) {
        List<Document> sampleMessages = Arrays.asList(
                new Document("senderId", "user1")
                        .append("receiverId", "user2")
                        .append("messageText", "Hi Gaurav!")
                        .append("timestamp", Instant.now())
                        .append("status", "SENT"),
                new Document("senderId", "user2")
                        .append("receiverId", "user1")
                        .append("messageText", "Hey Meenakshi!")
                        .append("timestamp", Instant.now())
                        .append("status", "DELIVERED"),
                new Document("senderId", "user1")
                        .append("receiverId", "user2")
                        .append("messageText", "Let’s catch up today.")
                        .append("timestamp", Instant.now())
                        .append("status", "SENT")
                        .append("attachmentUrl", "https://imgur.com/sample.png")
        );
        collection.insertMany(sampleMessages);
    }
}
