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

        int oldId = 1000;

        for (String line : data) {

            String[] parts = line.split(",", -1);

            if (parts.length >= 5) {

                String fullName = parts[0].trim();
                String userId = parts[1].trim();
                String username = parts[2].trim();
                String password = parts[3].trim();
                String role = parts[4].trim();

                if (role.equals("ADMIN")) {
                    users.add(new Admin(fullName, userId, username, password));
                } else {
                    users.add(new NormalUser(fullName, userId, username, password));
                }

            } else if (parts.length >= 3) {

                // Old file format support
                String username = parts[0].trim();
                String password = parts[1].trim();
                String role = parts[2].trim();

                oldId++;

                if (role.equals("ADMIN")) {
                    users.add(new Admin(username, String.valueOf(oldId),
                            username, password));
                } else {
                    users.add(new NormalUser(username, String.valueOf(oldId),
                            username, password));
                }
            }
        }
    }

    public boolean addUser(User user) {

        for (User u : users) {

            if (u.getUsername().equalsIgnoreCase(user.getUsername())) {
                return false;
            }

            if (u.getUserId().equals(user.getUserId())) {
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

    public int getTotalUsers() {
        return users.size();
    }
}
