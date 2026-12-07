package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;

import java.util.ArrayList;

public class AdminManager {

    private UserManager userManager;
    private UserDataManager userDataManager;

    public AdminManager() {
        userManager = new UserManager();
        userDataManager = new UserDataManager();
    }

    // Get all registered users
    public ArrayList<User> getAllUsers() {
        return userManager.getUsers();
    }

    // Get total registered users
    public int getTotalUsers() {
        return userManager.getTotalUsers();
    }

    // Delete a normal user and all associated data
    public boolean deleteUser(String userId) {

        User selectedUser = null;

        for (User user : userManager.getUsers()) {

            if (user.getUserId().equals(userId)) {
                selectedUser = user;
                break;
            }
        }

        if (selectedUser == null) {
            return false;
        }

        // Admin account cannot be deleted
        if (selectedUser instanceof Admin) {
            throw new IllegalArgumentException(
                    "Admin account cannot be deleted!"
            );
        }

        // Remove user from users list
        userManager.getUsers().remove(selectedUser);
        userManager.saveUsers();

        // Delete all financial data of this user
        deleteUserData("accounts.txt", userId);
        deleteUserData("transactions.txt", userId);
        deleteUserData("budgets.txt", userId);
        deleteUserData("loans.txt", userId);
        deleteUserData("transfers.txt", userId);

        return true;
    }

    // Remove all records belonging to a specific user
    private void deleteUserData(String fileName, String userId) {

        ArrayList<String> data
                = FileManager.readData(fileName);

        ArrayList<String> updatedData
                = new ArrayList<>();

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length == 0) {
                continue;
            }

            String ownerId = parts[0].trim();

            if (!ownerId.equals(userId)) {
                updatedData.add(line);
            }
        }

        FileManager.writeAll(fileName, updatedData);
    }
}
