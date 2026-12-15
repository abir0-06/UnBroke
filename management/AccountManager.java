package management;

import model.*;
import utility.FileManager;
import exception.InsufficientBalanceException;
import java.util.*;

public class AccountManager {

    private ArrayList<Account> accounts = new ArrayList<>();
    private String userId;

    public AccountManager(String userId) {
        if (userId == null || userId.trim().isEmpty() || userId.equals("ADMIN")) {
            throw new IllegalArgumentException("Invalid user ID!");
        }
        this.userId = userId;
        loadAccounts();
    }

    public void loadAccounts() {
        accounts.clear();
        ArrayList<String> data = FileManager.readData("accounts.txt");
        for (int i = 0; i < data.size(); i++) {

            String line = data.get(i);
            String[] parts = line.split(",", -1);

            if (parts.length == 5 && parts[0].trim().equals(userId)) {

                String name = parts[1].trim();
                double balance = Double.parseDouble(parts[2].trim());
                String type = parts[3].trim();
                String extra = parts[4].trim();

                if (type.equals("BANK")) {
                    accounts.add(new BankAccount(userId, name, balance, extra));
                } else if (type.equals("WALLET")) {
                    accounts.add(new Wallet(userId, name, balance, extra));
                }
            }
        }
    }

    public Account findAccount(String name) {

        for (int i = 0; i < accounts.size(); i++) {
            Account account = accounts.get(i);

            if (account.getAccountName().equals(name)) {
                return account;
            }
        }
        return null;
    }

    public void saveAccounts() {

        ArrayList<String> allData = FileManager.readData("accounts.txt");

        ArrayList<String> updatedData = new ArrayList<>();

        for (int i = 0; i < allData.size(); i++) {

            String line = allData.get(i);
            String[] parts = line.split(",", -1);
            if (parts.length > 0 && !parts[0].trim().equals(userId)) {
                updatedData.add(line);
            }
        }

        for (int i = 0; i < accounts.size(); i++) {
            Account account = accounts.get(i);
            updatedData.add(account.toFileString());
        }
        FileManager.writeAll("accounts.txt", updatedData);
    }

    public void addAccount(Account account) {

        if (!account.getUserId().equals(userId)) {
            throw new IllegalArgumentException("Invalid account owner!");
        } else if (findAccount(account.getAccountName()) != null) {
            throw new IllegalArgumentException("Account already exists!");
        }

        accounts.add(account);
        saveAccounts();
    }

    public void deposit(String name, double amount) {

        Account account = findAccount(name);

        if (account == null) {
            throw new IllegalArgumentException("Account not found!");
        }
        account.deposit(amount);
        saveAccounts();
    }

    public void withdraw(String name, double amount) throws InsufficientBalanceException {

        Account account = findAccount(name);
        if (account == null) {
            throw new IllegalArgumentException("Account not found!");
        }
        account.withdraw(amount);
        saveAccounts();
    }

    public boolean deleteAccount(String name) {

        Account account = findAccount(name);
        if (account == null) {
            return false;
        }
        if (account.getBalance() != 0) {
            throw new IllegalArgumentException("Balance must be zero before deletion!");
        }

        accounts.remove(account);
        saveAccounts();

        return true;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}
