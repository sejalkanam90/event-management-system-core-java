package eventmanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class User {

	private String userId;
	private String name;
	private String email;
	private String mobile;
	private List<Booking> bookings = new ArrayList<>();

	public User(String userId, String name, String email, String mobile) {
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
	}

	// Manage user bookings
	public void addBooking(Booking b) {
		bookings.add(b);
	}

	public void removeBooking(Booking b) {
		bookings.remove(b);
	}

	// Getters
	public String getUserId() {
		return userId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getMobile() {
		return mobile;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	@Override
	public String toString() {
		return userId + ": " + name + " | " + email + " | " + mobile;
	}
}
