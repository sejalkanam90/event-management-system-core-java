package eventmanagementsystem;

//Generates unique IDs
public class IdGenerator {

	private static int eventCounter = 1;
	private static int userCounter = 1;
	private static int bookingCounter = 1;

	public static String nextEventId() {
		return "E" + (eventCounter++);
	}

	public static String nextUserId() {
		return "U" + (userCounter++);
	}

	public static String nextBookingId() {
		return "B" + (bookingCounter++);
	}
}
