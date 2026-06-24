package com.learning.java.chapter11.ExpressiveJava;

import java.util.Map;
/**
 * Chapter 11: Advanced Java Concepts - Project Amber
 *
 * Author: Gaurav Agarwal
 * Version: 1.0
 *
 * Description:
 * Demonstrates modern Java readability features: Text Blocks, Switch Expressions, and var.
 * Use case models an Omni-channel notification orchestrator for an e-commerce system
 * that sends notifications across multiple channels (Email, Push, Webhook).
 *
 * Concepts Demonstrated:
 *  - Text Blocks (""" ... """) for readable multi-line HTML/JSON templates
 *  - Switch Expressions returning objects (arrow syntax and yield-less form)
 *  - var keyword for concise and type-safe local variable declarations
 */
enum EventType { ORDER_PLACED, PAYMENT_FAILED, SHIPPED, DELIVERED, RETURN_INITIATED }
record TemplateSpec(String channel, String subject, String body) {} //DTO returned by switch

public class NotificationOrchestrator {

 public static void main(String[] args) {
     var event = EventType.SHIPPED;
     var data = Map.of("orderId", "ORD1234", "customer", "Gaurav", "tracking", "TRK987");

     // pick template using a switch expression (returns a TemplateSpec)
     var spec = switch (event) {
         case ORDER_PLACED -> new TemplateSpec("email",
             "Your order is confirmed!",
             """
             <html>
               <body>
                 <h1>Thanks for your order, %s!</h1>
                 <p>Order <b>%s</b> is confirmed. We'll prepare it shortly.</p>
               </body>
             </html>
             """.formatted(data.get("customer"), data.get("orderId"))
         );
         case PAYMENT_FAILED -> new TemplateSpec("email",
             "Payment problem with your order",
             """
             <html>
               <body>
                 <h1>Payment Failed</h1>
                 <p>We couldn't process payment for order %s. Please retry.</p>
               </body>
             </html>
             """.formatted(data.get("orderId"))
         );
         case SHIPPED -> new TemplateSpec("both",
             "Your order has shipped!",
             // we can easily compose JSON payloads too with text blocks
             """
             {
               "event": "shipped",
               "orderId": "%s",
               "tracking": "%s",
               "message": "Your order is on the way!"
             }
             """.formatted(data.get("orderId"), data.get("tracking"))
         );
         case DELIVERED -> new TemplateSpec("push",
             "Delivered: Enjoy!",
             """
             <html><body>Delivered — enjoy your purchase!</body></html>
             """
         );
         case RETURN_INITIATED -> new TemplateSpec("email",
             "Return initiated",
             """
             <html>
               <body>
                 <p>Return created for order %s. We will process it soon.</p>
               </body>
             </html>
             """.formatted(data.get("orderId"))
         );
         default -> throw new IllegalArgumentException("Unsupported event type: " + event);
     };

     // var usage for clarity and concision
     var channel = spec.channel();
     var subject = spec.subject();
     var body = spec.body();

     // Route notification (pseudo-code for demonstration)
     System.out.printf("Routing notification via %s channel%n", channel);
     System.out.println("Subject: " + subject);
     System.out.println("Body:\n" + body);
     // sendEmail(subject, body) or sendPush(body) or postWebhook(jsonBody)
 }
}
