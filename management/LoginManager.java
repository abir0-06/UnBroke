package management;

import model.*;
import utility.FileManager;
import java.util.*;

public class LoginManager {

    public User login(String username, String password) {

        ArrayList<String> users = FileManager.readData("users.txt");

        for (int i = 0; i < users.size(); i++) {

            String line = users.get(i);
            String[] data = line.split(",", -1);

            if (data.length == 5) {

                String fullName = data[0].trim();
                String userId = data[1].trim();
                String savedUsername = data[2].trim();
                String savedPassword = data[3].trim();
                String role = data[4].trim();

                if (savedUsername.equals(username.trim()) && savedPassword.equals(password)) {
                    if (role.equals("ADMIN")) {
                        return new Admin(fullName, userId, savedUsername, savedPassword);
                    } else {
                        return new NormalUser(fullName, userId, savedUsername, savedPassword);
                    }
                }

            }

        }
        return null;
    }
}
