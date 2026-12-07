package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class LoginManager {

    public User login(String username, String password) {

        ArrayList<String> users = FileManager.readData("users.txt");

        for (String line : users) {

            String[] data = line.split(",", -1);

            // New format:
            // fullName, userId, username, password, role
            if (data.length >= 5) {

                String fullName = data[0].trim();
                String userId = data[1].trim();
                String savedUsername = data[2].trim();
                String savedPassword = data[3].trim();
                String role = data[4].trim();

                if (savedUsername.equals(username.trim())
                        && savedPassword.equals(password)) {

                    if (role.equals("ADMIN")) {
                        return new Admin(
                                fullName, userId,
                                savedUsername, savedPassword
                        );
                    } else {
                        return new NormalUser(
                                fullName, userId,
                                savedUsername, savedPassword
                        );
                    }
                }
            } // Old format:
            // username, password, role
            else if (data.length >= 3) {

                String savedUsername = data[0].trim();
                String savedPassword = data[1].trim();
                String role = data[2].trim();

                if (savedUsername.equals(username.trim())
                        && savedPassword.equals(password)) {

                    if (role.equals("ADMIN")) {
                        return new Admin(savedUsername, savedPassword);
                    } else {
                        return new NormalUser(savedUsername, savedPassword);
                    }
                }
            }
        }

        return null;
    }
}
