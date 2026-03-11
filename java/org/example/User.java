package org.example;

import java.util.ArrayList;
import java.util.List;

public class
User {
    private final String name;
    private final String role;
    private final String email;
    private final List<Alert> alerts =  new ArrayList<>();

    public User(String name, String role, String email) throws UserException {
        if (name == null || name.trim().isEmpty() || role == null || role.trim().isEmpty()) {
            throw new UserException("Name and role can't be empty.");
        }
        this.name = name;
        this.role = role;
        this.email = email;
    }

    public void addAlert(Alert alert) {
        alerts.add(alert);
    }

    public List<Alert> getAlerts() {
        return new ArrayList<>(alerts);
    }

    public String getName() { return name; }
    public String getRole() { return role; }
    public String getEmail() { return email; }
}
