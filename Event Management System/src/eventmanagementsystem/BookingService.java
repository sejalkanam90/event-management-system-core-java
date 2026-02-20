package eventmanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class BookingService {

	private List<Booking> bookings = new ArrayList<>();

	public Booking book(User user, Event event, int seats, String bookingId) {
		
		// Check seat availability
		if (!event.bookSeats(seats)) {
			System.out.println("Error: Only " + event.getAvailableSeats() + " seats are available!");
			return null;
		}
		Booking booking = new Booking(bookingId, user, event, seats);
		bookings.add(booking);
		user.addBooking(booking);
		return booking;
	}

	// Cancel booking
	public void cancel(Booking booking) {
		if (bookings.remove(booking)) {
			booking.getEvent().cancelSeats(booking.getSeats());
			booking.getUser().removeBooking(booking);
		}
	}
	
	// Get all bookings

	public List<Booking> getAllBookings() {
		return bookings;
	}
	
	// Find booking by ID

	public Booking getById(String id) {
		return bookings.stream().filter(b -> b.getBookingId().equalsIgnoreCase(id)).findFirst().orElse(null);
	}

	// Get bookings of specific user
	public List<Booking> getByUserId(String userId) {
		List<Booking> list = new ArrayList<>();
		for (Booking b : bookings) {
			if (b.getUser().getUserId().equalsIgnoreCase(userId))
				list.add(b);
		}
		return list;
	}
}
