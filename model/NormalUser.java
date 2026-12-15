package model;

public class NormalUser extends User {

    public NormalUser(String fullName, String useId, String username, String password) {
        super(fullName, useId, username, password);
    }

    @Override
    public String getRole() {
        return "USER";
    }

}
