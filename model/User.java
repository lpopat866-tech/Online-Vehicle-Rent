package model;

public class User {
    private String username;
    private String password;
    private String role;

    // Constructor (default role = customer)
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.role = "customer";
    }

    // Overloaded Constructor
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Methods (Getters)
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    // Method (Setter example)
    public void setRole(String role) {
        this.role = role;
    }

    // Utility Method
    public boolean isAdmin() {
        return role.equalsIgnoreCase("admin");
    }

    @Override
    public String toString() {
        return username + " (" + role + ")";
    }
}