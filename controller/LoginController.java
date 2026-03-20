package controller;

import model.User;
import utils.Session;

import java.util.ArrayList;

public class LoginController {
    private ArrayList<User> users = new ArrayList<>();

    public LoginController() {
        users.add(new User("admin", "admin123", "admin"));
        users.add(new User("user", "user123", "customer"));
    }

    public String login(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return "Please fill all fields";
        }

        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                Session.setUser(u);
                return "SUCCESS:" + u.getRole();
            }
        }

        return "Invalid username or password";
    }
}
