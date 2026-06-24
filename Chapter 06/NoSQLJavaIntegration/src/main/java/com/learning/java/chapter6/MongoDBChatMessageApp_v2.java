/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - NoSQL Java Integration
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package main.java.com.learning.java.chapter6;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;
import org.bson.json.JsonWriterSettings;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

import de.flapdoodle.embed.mongo.MongodExecutable;
import de.flapdoodle.embed.mongo.MongodProcess;
import de.flapdoodle.embed.mongo.MongodStarter;
import de.flapdoodle.embed.mongo.config.ImmutableMongodConfig;
import de.flapdoodle.embed.mongo.config.MongodConfig;
import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.process.runtime.Network;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;

public class MongoDBChatMessageApp_v2 {

    private static final JsonWriterSettings prettyPrint = JsonWriterSettings.builder().indent(true).build();

    public static void main(String[] args) throws Exception {
        int port = 27017;

        // Start Embedded MongoDB
        MongodStarter starter = MongodStarter.getDefaultInstance();
        ImmutableMongodConfig mongodConfig = MongodConfig.builder()
                .version(de.flapdoodle.embed.mongo.distribution.Version.Main.PRODUCTION)
                .net(new Net(port, Network.localhostIsIPv6()))
                .build();

        MongodExecutable mongodExecutable = starter.prepare(mongodConfig);
        MongodProcess mongod = mongodExecutable.start();

        try (MongoClient mongoClient = MongoClients.create("mongodb://localhost:" + port)) {
            MongoDatabase database = mongoClient.getDatabase("ChatApp");
            MongoCollection<Document> messages = database.getCollection("messages");

            // Clear old data
            messages.drop();

            // Insert sample messages
            insertSampleMessages(messages);

            // Messages by user1
            System.out.println("\n📩 Messages sent by user1:");
            messages.find(Filters.eq("senderId", "user1"))
                    .forEach(doc -> System.out.println(doc.toJson(prettyPrint)));

            // Last 10 messages between user1 and user2
            System.out.println("\n🔁 Last 10 messages between user1 and user2:");
            messages.find(Filters.or(
                        Filters.and(Filters.eq("senderId", "user1"), Filters.eq("receiverId", "user2")),
                        Filters.and(Filters.eq("senderId", "user2"), Filters.eq("receiverId", "user1"))
                    ))
                    .sort(new Document("timestamp", -1))
                    .limit(10)
                    .forEach(doc -> System.out.println(doc.toJson(prettyPrint)));

            // Update message with reactions
            Document message = messages.find(Filters.eq("messageText", "Hi Gaurav!")).first();
            if (message != null) {
                ObjectId id = message.getObjectId("_id");
                messages.updateOne(Filters.eq("_id", id),
                        Updates.pushEach("reactions", Arrays.asList("👍", "😂")));
                System.out.println("\n✨ Updated message with reactions:");
                System.out.println(messages.find(Filters.eq("_id", id)).first().toJson(prettyPrint));
            }

            // Unread messages
            System.out.println("\n📬 Unread messages for user2:");
            messages.find(Filters.and(
                    Filters.eq("receiverId", "user2"),
                    Filters.eq("status", "SENT")
            )).forEach(doc -> System.out.println(doc.toJson(prettyPrint)));

        } finally {
            mongod.stop();
            mongodExecutable.stop();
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
