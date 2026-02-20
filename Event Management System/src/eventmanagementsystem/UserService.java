package eventmanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class UserService {

	private List<User> users = new ArrayList<>();

	// Register new user
	public void register(User u) {
		users.add(u);
	}

	// Get all users
	public List<User> getAllUsers() {
		return users;
	}

	// Find user by ID
	public User getById(String id) {
		return users.stream().filter(u -> u.getUserId().equalsIgnoreCase(id)).findFirst().orElse(null);
	}
}
