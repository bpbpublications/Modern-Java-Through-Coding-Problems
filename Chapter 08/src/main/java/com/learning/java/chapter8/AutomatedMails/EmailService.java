package com.learning.java.chapter8.AutomatedMails;

import java.util.Properties;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailService 
{
    private static final String smtpHost = "127.0.0.1";
    private static final int 	smtpPort = 1025;
    private static Session session;   // Singleton session
    private EmailService() {}  // prevent instantiation
    public static void setupMail() {
    	if (session != null) return;  // prevent re-initialization
    	
        Properties props = new Properties();
        props.put("mail.smtp.host", smtpHost);
        props.put("mail.smtp.port", String.valueOf(smtpPort));
        props.put("mail.smtp.auth", "false"); 				// MailHog doesn’t need auth
        props.put("mail.smtp.starttls.enable", "false");
        props.put("mail.smtp.connectiontimeout", "5000");  // 5 sec timeout
        props.put("mail.smtp.timeout", "5000");           // 5 sec timeout
        session = Session.getInstance(props);
        session.setDebug(true);   // enable debug
	}

	public static void sendMail(String from, String to, String subject, String body) throws MessagingException {
        if (session == null) {
            throw new IllegalStateException("Email session not initialized. Call setupMail() first.");
        }
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        message.setText(body);

        Transport.send(message);
        System.out.println("Email sent successfully");
    }
	
    public static void main(String[] args)
    {
    	setupMail();
        try 
        {
        	String subject = "Test Mail with MailHog";
        	String body = "This is a test email captured by MailHog.";
        	sendMail("gaurav.agarwal@test.com", "receiver@test.com", subject, body);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}


