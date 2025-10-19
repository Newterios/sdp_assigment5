package facade;

import domain.User;
import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    private Map<String, User> users;

    public UserRepository() {
        this.users = new HashMap<>();
        initializeUsers();
    }

    private void initializeUsers() {
        users.put("user1", new User("user1", "John Doe", "john@example.com"));
        users.put("user2", new User("user2", "Jane Smith", "jane@example.com"));
    }

    public User findUserById(String userId) {
        return users.get(userId);
    }

    public boolean userExists(String userId) {
        return users.containsKey(userId);
    }
}