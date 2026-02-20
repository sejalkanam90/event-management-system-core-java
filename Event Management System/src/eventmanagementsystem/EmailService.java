package eventmanagementsystem;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailService {

	private static final String SENDER_EMAIL = "sejalkanam7@gmail.com";
	private static final String PASSWORD = System.getenv("EMAIL_APP_PASSWORD");
	
	
	// Send booking confirmation email
	public static void sendBookingConfirmationEmail(String toEmail, String userName, String eventName, String location,
			String date, int seats, double amount, String bookingId) {

		String subject = "Booking Confirmation - " + eventName;

		String message = "Dear " + userName + ",\n\n" + "Your booking has been successfully confirmed.\n\n"
				+ "Event Details:\n" + "-------------------------\n" + "Event Name   : " + eventName + "\n"
				+ "Location     : " + location + "\n" + "Event Date   : " + date + "\n" + "Seats Booked : " + seats
				+ "\n\n" + "Payment Details:\n" + "-------------------------\n" + "Total Amount Paid : ₹" + amount
				+ "\n" + "Booking ID        : " + bookingId + "\n\n" + "Regards,\nEvent Management Team";

		sendEmail(toEmail, subject, message);
	}
    
	// Internal method to send email
	private static void sendEmail(String to, String subject, String body) {
		try {
			Properties props = new Properties();
			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.smtp.host", "smtp.gmail.com");
			props.put("mail.smtp.port", "587");

			Session session = Session.getInstance(props, new Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(SENDER_EMAIL, PASSWORD);
				}
			});

			Message msg = new MimeMessage(session);
			msg.setFrom(new InternetAddress(SENDER_EMAIL));
			msg.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
			msg.setSubject(subject);
			msg.setText(body);

			Transport.send(msg);
			System.out.println("Email sent successfully to " + to);

		} catch (Exception e) {
			System.out.println("Email sending failed!");
			e.printStackTrace();
		}
	}
}
