package eventmanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class EventService {

	private List<Event> events = new ArrayList<>();

	// Add new event
	public void addEvent(Event e) {
		events.add(e);
	}
	
	// Get all events
	public List<Event> getAllEvents() {
		return events;
	}

	// Find event by ID
	public Event getById(String id) {
		return events.stream().filter(e -> e.getEventId().equalsIgnoreCase(id)).findFirst().orElse(null);
	}
}
