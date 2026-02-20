package eventmanagementsystem;

public class Booking {
	private String bookingId;
	private User user;
	private Event event;
	private int seats;
	
	
	// Constructor
	public Booking(String bookingId, User user, Event event, int seats) {
		this.bookingId = bookingId;
		this.user = user;
		this.event = event;
		this.seats = seats;
	}

	// Getters
	public String getBookingId() {
		return bookingId;
	}

	public User getUser() {
		return user;
	}

	public Event getEvent() {
		return event;
	}

	public int getSeats() {
		return seats;
	}
	
	// Display booking details

	@Override
	public String toString() {
		return "Booking ID: " + bookingId + " | User: " + user.getUserId() + " | Event: " + event.getEventId()
				+ " | Seats: " + seats;
	}
}
