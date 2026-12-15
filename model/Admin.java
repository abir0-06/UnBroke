package model;

public class Admin extends User {

    public Admin(String fullName, String useId, String username, String password) {
        super(fullName, useId, username, password);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

}
