package com.learning.java.chapter8.AutomatedMails;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

public class SecureEmailService 
{
    private static final String smtpHost = "127.0.0.1";
    private static final int 	smtpPort = 1025;
    private static Session session;   // Singleton session
    private SecureEmailService() {}  // prevent instantiation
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

    public static void sendMail(String from, String to, String subject, String htmlBody, File attachment)
            throws MessagingException, IOException {
        if (session == null) {
            throw new IllegalStateException("Email session not initialized. Call setupMail() first.");
        }
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);

        Multipart multipart = new MimeMultipart();

        // HTML body
        MimeBodyPart htmlPart = new MimeBodyPart();

        String fileInfoHtml = "";
        if (attachment != null && attachment.exists()) {
            long fileSizeKB = attachment.length() / 1024;
            Date lastModified = new Date(attachment.lastModified());
            String formattedDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(lastModified);

            fileInfoHtml = String.format("""
                <h3>Attachment Info</h3>
                <ul>
                    <li><b>Name:</b> %s</li>
                    <li><b>Size:</b> %d KB</li>
                    <li><b>Last Modified:</b> %s</li>
                    <li><b>Download Link:</b> <a href="file:///%s">%s</a></li>
                </ul>
                """,
                    attachment.getName(), fileSizeKB, formattedDate,
                    attachment.getAbsolutePath().replace("\\", "/"), attachment.getName()
            );
        }

        String htmlContent = String.format("""
            <html>
            <body style="font-family: Arial, sans-serif; color:#333;">
                <h2 style="color:#2E86C1;">Hello from MailHog!</h2>
                <p>This is a <b>test email</b> with <span style="color:green;">HTML formatting</span>.</p>
                <table border="1" cellpadding="8" cellspacing="0" style="border-collapse:collapse;">
                    <tr style="background-color:#f2f2f2;"><th>Feature</th><th>Status</th></tr>
                    <tr><td>Email Capture</td><td>✅ Enabled</td></tr>
                    <tr><td>Virus Scan</td><td>✅ Active</td></tr>
                </table>
                %s
                <p>Visit <a href="http://localhost:8025">MailHog UI</a> for details.</p>
            </body>
            </html>
        """, fileInfoHtml);
        
        
        htmlPart.setContent(htmlContent, "text/html; charset=utf-8");
        multipart.addBodyPart(htmlPart);

        // Attachment (only if clean)
        if (attachment != null) {
            if (!scanFileWithClamAV(attachment)) {
                throw new SecurityException("Attachment blocked: Virus detected!");
            }
            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(attachment);
            multipart.addBodyPart(attachmentPart);
        }

        message.setContent(multipart);

        Transport.send(message);
        System.out.println("Email sent successfully with HTML content and attachment (if clean).");
    }
	
    /**
     * Scans file with ClamAV daemon before attaching
     */
    private static boolean scanFileWithClamAV(File file) {
        try (Socket socket = new Socket("127.0.0.1", 3310);
             FileInputStream fis = new FileInputStream(file);
             OutputStream os = socket.getOutputStream()) {

            // Send INSTREAM command
            os.write("zINSTREAM\0".getBytes());
            os.flush();

            byte[] buffer = new byte[2048];
            int read;
            while ((read = fis.read(buffer)) != -1) {
                byte[] chunkSize = new byte[] {
                        (byte)((read >> 24) & 0xff),
                        (byte)((read >> 16) & 0xff),
                        (byte)((read >> 8) & 0xff),
                        (byte)(read & 0xff)};
                os.write(chunkSize);
                os.write(buffer, 0, read);
            }
            os.write(new byte[]{0,0,0,0});
            os.flush();

            // Read response
            byte[] response = socket.getInputStream().readAllBytes();
            String result = new String(response);
            System.out.println("ClamAV Scan Result: " + result);
            return !result.contains("FOUND"); // true if clean

        } catch (IOException e) {
            e.printStackTrace();
            return false; // fail closed
        }
    }	
	
    public static void main(String[] args)
    {
    	setupMail();
        try 
        {
        	String subject = "Test Mail with Attachment Info";
        	String body = "This is a test email captured by MailHog.";
        	File file = new File("C:/data/prod/FTP/Processed/Euroclear_NI_01_09_2025_v1.dat"); // Example attachment
        	sendMail("gaurav.agarwal@test.com", "receiver@test.com", subject, body, file);

        } catch (MessagingException | IOException e) {
            e.printStackTrace();
        }
    }
}


