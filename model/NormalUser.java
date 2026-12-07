package com.unbroke.model;

public class NormalUser extends User {

    public NormalUser(String fullName, String userId,
            String username, String password) {
        super(fullName, userId, username, password);
    }

    public NormalUser(String username, String password) {
        super(username, "0", username, password);
    }

    @Override
    public String getRole() {
        return "USER";
    }
}
