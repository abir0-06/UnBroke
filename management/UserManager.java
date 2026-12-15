package management;

import model.*;
import utility.FileManager;
import java.util.*;

public class UserManager {

    public boolean registerUser(NormalUser user) {
        ArrayList<String> users = FileManager.readData("users.txt");
        
        for (int i = 0; i < users.size(); i++) {
            
            String line = users.get(i);
            String[] data = line.split(",", -1);
            
            if (data.length == 5) {
                
                String fullName = data[0].trim();
                String userId = data[1].trim();
                String username = data[2].trim();
                String password = data[3].trim();
                String role = data[4].trim();

                if (userId.equals(user.getUserId()) || username.equals(user.getUsername())) {
                    return false;
                }
            }
        }
        FileManager.saveData("users.txt", user.toFileString());
        return true;
    }

    public ArrayList<User> getAllUsers() {
        ArrayList<User> result = new ArrayList<>();
        ArrayList<String> users = FileManager.readData("users.txt");

        for (int i = 0; i < users.size(); i++) {
            String line = users.get(i);
            String[] data = line.split(",", -1);
            if (data.length == 5) {
                String fullName = data[0].trim();
                String userId = data[1].trim();
                String username = data[2].trim();
                String password = data[3].trim();
                String role = data[4].trim();
                if (role.equals("ADMIN")) {
                    result.add(new Admin(fullName, userId, username, password));
                } else {
                    result.add(new NormalUser(fullName, userId, username, password));
                }
            }
        }
        return result;
    }
}
