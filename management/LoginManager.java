package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class LoginManager {

    public User login(String username, String password) {

        ArrayList<String> users = FileManager.readData("users.txt");

        for (String line : users) {

            String[] data = line.split(",");

            if (data.length >= 3) {

                String savedUsername = data[0].trim();
                String savedPassword = data[1].trim();
                String role = data[2].trim();

                if (savedUsername.equals(username)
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
