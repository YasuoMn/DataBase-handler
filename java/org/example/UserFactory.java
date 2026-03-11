package org.example;

public class UserFactory {

    public UserFactory() {}

    public User createUserByRole(String name, String role, String email, String department,
                                 Integer clearance) throws UserException {
        switch (role) {
            case "Admin":
                return new Admin(name, role, email, department, clearance);
            case "Operator":
                return new Operator(name, role, email, department);
            default:
                return new User(name, role, email);
        }
    }
}
