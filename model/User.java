package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public abstract class User implements FileStorable {

    private String fullName;
    private String userId;
    private String username;
    private String password;

    public User(String fullName, String userId,
            String username, String password) {

        this.fullName = fullName;
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    // Backward-compatible constructor
    public User(String username, String password) {
        this(username, "0", username, password);
    }

    public String getFullName() {
        return fullName;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public abstract String getRole();

    @Override
    public String toFileString() {
        return fullName + "," + userId + ","
                + username + "," + password + "," + getRole();
    }
}
