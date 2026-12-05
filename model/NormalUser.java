package com.unbroke.model;

public class NormalUser extends User {

    public NormalUser(String username, String password) {
        super(username, password);
    }

    @Override
    public String getRole() {
        return "USER";
    }

}
