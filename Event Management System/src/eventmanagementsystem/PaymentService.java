package eventmanagementsystem;

public class PaymentService {

	public boolean processPayment(String bookingId, double amount) {
		System.out.println("Payment of ₹" + (int) amount + " processed for Booking ID: " + bookingId);
		return true;
	}
}
