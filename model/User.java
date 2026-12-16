package model;

import interfacepkg.FileStorable;

public abstract class User implements FileStorable {

    private String fullName;
    private String userId;
    private String username;
    private String password;

    public User(String fullName, String userId, String username, String password) {
        this.fullName = fullName;
        this.userId = userId;
        this.username = username;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public abstract String getRole();

    public String toFileString() {
        return fullName + "," + userId + "," + username + "," + password + "," + getRole();
    }

}
