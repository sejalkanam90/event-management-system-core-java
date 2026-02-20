package eventmanagementsystem;

import java.util.List;
import java.util.Scanner;


public class Main {

	// Service objects to manage events, users, bookings and payments
	private static final EventService eventService = new EventService();
	private static final UserService userService = new UserService();
	private static final BookingService bookingService = new BookingService();
	private static final PaymentService paymentService = new PaymentService();

	// Scanner for user input
	private static final Scanner scanner = new Scanner(System.in);

	
	public static void main(String[] args) {

		// Add default events at startup
		seedData();

		
		while (true) {
			System.out.println("\n=== Event Management System ===");
			System.out.println("1. Add Event");
			System.out.println("2. View Events");
			System.out.println("3. Register User");
			System.out.println("4. View Users");
			System.out.println("5. Book Event");
			System.out.println("6. View All Bookings");
			System.out.println("7. Cancel Booking");
			System.out.println("8. View User Bookings");
			System.out.println("9. Exit");
			System.out.print("Enter your Choice: ");

			// Handle user choice
			switch (readInt()) {
			case 1 -> addEvent();
			case 2 -> show(eventService.getAllEvents());
			case 3 -> registerUser();
			case 4 -> show(userService.getAllUsers());
			case 5 -> bookEvent();
			case 6 -> show(bookingService.getAllBookings());
			case 7 -> cancelBooking();
			case 8 -> viewUserBookings();
			case 9 -> {
				System.out.println("Thank you!");
				System.exit(0);
			}
			default -> System.out.println("Invalid choice!");
			}
		}
	}

	// Adds sample events initially
	private static void seedData() {
		eventService.addEvent(new Event(IdGenerator.nextEventId(), "Music Night", "Pune", "20/11/2025", 100));
		eventService.addEvent(new Event(IdGenerator.nextEventId(), "Art Exhibition", "Mumbai", "05/12/2025", 50));
	}

	// Adds a new event
	private static void addEvent() {
		Event e = new Event(IdGenerator.nextEventId(), readStr("Name: "), readStr("Location: "),
				readStr("Date (dd/mm/yyyy): "), readInt("Capacity: "));
		eventService.addEvent(e);
		System.out.println("Event added successfully!");
	}

	// Registers a new user
	private static void registerUser() {
		User u = new User(IdGenerator.nextUserId(), readStr("Name: "), readStr("Email: "), readStr("Mobile: "));
		userService.register(u);
		System.out.println("User registered. ID: " + u.getUserId());
	}

	// Books an event for a user
	private static void bookEvent() {

		// Fetch user
		User u = userService.getById(readStr("User ID: ").toUpperCase());
		if (u == null) {
			System.out.println("User not found!");
			return;
		}

		// Show available events
		show(eventService.getAllEvents());

		// Fetch event
		Event e = eventService.getById(readStr("Event ID: ").toUpperCase());
		if (e == null) {
			System.out.println("Event not found!");
			return;
		}

		// Seat booking and payment
		int seats = readInt("Seats: ");
		double total = seats * 500;

		Booking b = bookingService.book(u, e, seats, IdGenerator.nextBookingId());

		// Confirm booking after successful payment
		if (b != null && paymentService.processPayment(b.getBookingId(), total)) {
			System.out.println("Booking confirmed!");

			// Send confirmation email
			EmailService.sendBookingConfirmationEmail(u.getEmail(), u.getName(), e.getName(), e.getLocation(),
					e.getDate(), seats, total, b.getBookingId());
		}
	}

	// Cancels an existing booking
	private static void cancelBooking() {
		String bookingId = readStr("Enter Booking ID: ").toUpperCase();
		Booking b = bookingService.getById(bookingId);

		if (b == null) {
			System.out.println("Booking not found!");
			return;
		}

		bookingService.cancel(b);
		System.out.println("Booking cancelled successfully!");
	}

	// Displays bookings of a specific user
	private static void viewUserBookings() {
		String userId = readStr("Enter User ID: ").toUpperCase();
		List<Booking> list = bookingService.getByUserId(userId);

		if (list.isEmpty())
			System.out.println("No bookings found.");
		else
			show(list);
	}

	// Displays list data
	private static void show(List<?> list) {
		if (list.isEmpty())
			System.out.println("No data available.");
		else
			list.forEach(System.out::println);
	}

	// Reads string input
	private static String readStr(String msg) {
		System.out.print(msg);
		return scanner.nextLine();
	}

	// Reads integer input without message
	private static int readInt() {
		return Integer.parseInt(scanner.nextLine());
	}

	// Reads integer input with message
	private static int readInt(String msg) {
		System.out.print(msg);
		return Integer.parseInt(scanner.nextLine());
	}
}
