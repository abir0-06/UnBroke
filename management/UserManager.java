package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class UserManager {

    private ArrayList<User> users = new ArrayList<>();

    public UserManager() {
        loadUsers();
    }

    public void loadUsers() {

        users.clear();

        ArrayList<String> data = FileManager.readData("users.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 3) {

                String username = parts[0].trim();
                String password = parts[1].trim();
                String role = parts[2].trim();

                if (role.equals("ADMIN")) {
                    users.add(new Admin(username, password));
                } else {
                    users.add(new NormalUser(username, password));
                }
            }
        }
    }

    public boolean addUser(User user) {

        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return false;
            }
        }

        users.add(user);
        saveUsers();

        return true;
    }

    public void saveUsers() {

        ArrayList<String> data = new ArrayList<>();

        for (User user : users) {
            data.add(user.toFileString());
        }

        FileManager.writeAll("users.txt", data);
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}
