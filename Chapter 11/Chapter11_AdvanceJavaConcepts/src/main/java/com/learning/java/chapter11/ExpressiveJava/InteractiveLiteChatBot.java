package com.learning.java.chapter11.ExpressiveJava;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Chapter 11: Advanced Java Concepts - Project Amber
 * 
 * Author: Gaurav Agarwal
 * Version: 1.1
 * 
 * Description:
 * Interactive Lite ChatBot to demonstrate the power of Records
 * Features:
 *  - Immutable fields
 *  - Automatic getters
 *  - Compact constructor with validation
 *  - Custom methods (display)
 *  - Auto-generated toString, equals, and hashCode
 *  - Multiple users and message threads
 *  - User login shown in chat history
 *  - Creative User field: status
 */
public class InteractiveLiteChatBot {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy: HH:mm:ss");

    // -------------------------
    // Nested User Record
    // -------------------------
    public static record User(int id, String name, String status) {}

    // -------------------------
    // Nested Message Record
    // -------------------------
    public static record Message(User sender, User receiver, 
    		                     String content, LocalDateTime timestamp, boolean system) {

        // Compact constructor for validation
        public Message {
            if (content == null || content.isBlank()) {
                throw new IllegalArgumentException("Message can't be empty");
            }
            if (!system && (sender == null || receiver == null)) {
                throw new IllegalArgumentException("Sender and Receiver can't be null");
            }
        }

        // Convenience constructor for automatic timestamp
        public Message(User sender, User receiver, String content) {
            this(sender, receiver, content, LocalDateTime.now(),false);
        }
        
        // Convenience constructor for automatic timestamp
        public Message(User sender, User receiver, String content, boolean system) {
            this(sender, receiver, content, LocalDateTime.now(),system);
        }

        // Display method
        public void display() {
        	if(system) {
        		System.out.printf("[%s] [New User Login]: ID:%s, Name: %s, Status: %s%n", 
        				timestamp.format(FORMATTER), sender.id(), sender.name(), sender.status());
        	} else {
                System.out.printf("[%s] [%s -> %s]: %s%n",
                        timestamp.format(FORMATTER), sender.name(), receiver.name(), content);        		
        	}

        }
    }

    // -------------------------
    // Messaging System Logic
    // -------------------------
    private final List<Message> messages = new ArrayList<>();
    

    public void sendMessage(User sender, User receiver, String content) {
        messages.add(new Message(sender, receiver, content));    
    }
    public void sendMessage(User sender, User receiver, String content, boolean system) {
        messages.add(new Message(sender, receiver, content,system));    
    }

    public void showMessages() {
        System.out.println("\n---- Chat History ----");
        messages.forEach(Message::display);
        System.out.println("----------------------\n");
    }

    // -------------------------
    // Main Method - Demo
    // -------------------------
    public static void main(String[] args) {
        InteractiveLiteChatBot chatSystem = new InteractiveLiteChatBot();

        // Create multiple users
        User gaurav = new User(1, "Gaurav","Online");
        User parag = new User(2, "Parag","Busy");
        User shivank = new User(3, "Shivank","Online");


        chatSystem.sendMessage(gaurav, null, "Logged-In", true);
        chatSystem.sendMessage(parag, null, "Logged-In", true);
        chatSystem.sendMessage(gaurav, parag, "Hi Parag! How are you?");
        chatSystem.sendMessage(parag, gaurav, "Hey Gaurav! I'm good, thanks!");
        chatSystem.sendMessage(shivank, null, "Logged-In", true);
        chatSystem.sendMessage(gaurav, shivank, "Hi Shivank, welcome to the chat!");
        chatSystem.sendMessage(shivank, gaurav, "Thanks Gaurav! Happy to join.");
        chatSystem.sendMessage(parag, shivank, "Hello Shivank!");
        chatSystem.sendMessage(shivank, parag, "Hi Parag!");

        // Display chat history
        chatSystem.showMessages();
        
        System.out.println("**** Demo toString() ****");
        System.out.printf("User details: %s%n",gaurav ); // Demonstrate 
        System.out.println();
        // -------------------------
        // Demonstrate equals() and hashCode()
        // -------------------------
        System.out.println("**** Demo equals() and hashCode() ****");
        Message msg1 = new Message(gaurav, parag, "Duplicate message test");
        Message msg2 = new Message(gaurav, parag, "Duplicate message test");
        System.out.println("msg1.equals(msg2)? " + msg1.equals(msg2));
        System.out.println("msg1.hashCode(): " + msg1.hashCode());
        System.out.println("msg2.hashCode(): " + msg2.hashCode());

        User gaurav2 = new User(4, "Gaurav","Busy");
        System.out.println("gaurav.equals(gaurav2)? " + gaurav.equals(gaurav2));
        System.out.println("gaurav.hashCode(): " + gaurav.hashCode());
        System.out.println("gaurav2.hashCode(): " + gaurav2.hashCode());
        System.out.println();

        // -------------------------
        // Immutability demo
        // -------------------------
        System.out.println("**** Immutability Demo ****");
        System.out.println("Original Gaurav Name: " + gaurav.name());
        // gaurav.name = "New Name"; // ❌ Not allowed
        System.out.println("Attempting to modify record fields will fail at compile-time.");
    }
}
