package demo.util;

import java.util.Properties;
import javax.mail.*;    
import javax.mail.internet.*; 

public class Emailer {

    public static void sendEmail(String recipient) {
        Properties props = new Properties();

//        props.put("mail.smtp.host", "smtp.smu.edu.sg");

        String username = "Vindyanggiono59@gmail.com";     // put your gmail here
        String password = "jwsb hlcn mmrf xcpm";    // put your app password here

        Properties properties = System.getProperties();
		properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            public PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        }); 

        try {

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("is442@gmail.com"));

            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
            message.setSubject("Testing");
            message.setText("Happy Happy Joy Joy!");

            Transport.send(message);


        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}