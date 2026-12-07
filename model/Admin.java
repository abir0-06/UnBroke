package com.unbroke.model;

public class Admin extends User {

    public Admin(String fullName, String userId,
            String username, String password) {
        super(fullName, userId, username, password);
    }

    public Admin(String username, String password) {
        super(username, "0", username, password);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
