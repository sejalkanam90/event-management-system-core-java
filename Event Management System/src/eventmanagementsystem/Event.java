package eventmanagementsystem;

public class Event {

	private String eventId;
	private String name;
	private String location;
	private String date;
	private int capacity;
	private int bookedSeats;
	
	// Constructor
	public Event(String eventId, String name, String location, String date, int capacity) {
		this.eventId = eventId;
		this.name = name;
		this.location = location;
		this.date = date;
		this.capacity = capacity;
		this.bookedSeats = 0;
	}


	// Book seats for event
	public boolean bookSeats(int seats) {
		if (seats <= 0 || bookedSeats + seats > capacity)
			return false;
		bookedSeats += seats;
		return true;
	}
	
	// Cancel booked seats

	public void cancelSeats(int seats) {
		bookedSeats -= seats;
		if (bookedSeats < 0)
			bookedSeats = 0;
	}
    
	// Available seats
	public int getAvailableSeats() {
		return capacity - bookedSeats;
	}

	// Getters
	public String getEventId() {
		return eventId;
	}

	public String getName() {
		return name;
	}

	public String getLocation() {
		return location;
	}

	public String getDate() {
		return date;
	}

	public int getCapacity() {
		return capacity;
	}

	public int getBookedSeats() {
		return bookedSeats;
	}

	@Override
	public String toString() {
		return "[" + eventId + "] " + name + " at " + location + " on " + date + " (" + getAvailableSeats() + "/"
				+ capacity + " seats available)";
	}
}
