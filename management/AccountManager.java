package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;

import java.util.ArrayList;

public class AccountManager {

    private ArrayList<Account> accounts = new ArrayList<>();
    private String userId;

    public AccountManager(String userId) {

        if (userId == null || userId.trim().isEmpty()
                || userId.equals("ADMIN")) {
            throw new IllegalArgumentException(
                    "Valid user ID required!"
            );
        }

        this.userId = userId;
        loadAccounts();
    }

    public void loadAccounts() {

        accounts.clear();

        ArrayList<String> data
                = FileManager.readData("accounts.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 5) {

                String ownerId = parts[0].trim();

                if (!ownerId.equals(userId)) {
                    continue;
                }

                String name = parts[1].trim();
                double balance
                        = Double.parseDouble(parts[2].trim());

                String type = parts[3].trim();
                String extra = parts[4].trim();

                if (type.equals("BANK")) {

                    accounts.add(
                            new BankAccount(
                                    ownerId, name, balance, extra
                            )
                    );

                } else if (type.equals("WALLET")) {

                    accounts.add(
                            new Wallet(
                                    ownerId, name, balance, extra
                            )
                    );
                }
            }
        }
    }

    public void addAccount(Account account) {

        if (!account.getUserId().equals(userId)) {
            throw new IllegalArgumentException(
                    "Invalid account owner!"
            );
        }

        if (findAccount(account.getAccountName()) != null) {
            throw new IllegalArgumentException(
                    "Account already exists!"
            );
        }

        accounts.add(account);
        saveAccounts();
    }

    public Account findAccount(String name) {

        for (Account account : accounts) {

            if (account.getAccountName()
                    .equalsIgnoreCase(name)) {
                return account;
            }
        }

        return null;
    }

    public void deposit(String name, double amount) {

        Account account = findAccount(name);

        if (account == null) {
            throw new IllegalArgumentException(
                    "Account not found!"
            );
        }

        account.deposit(amount);
        saveAccounts();
    }

    public void withdraw(String name, double amount) {

        Account account = findAccount(name);

        if (account == null) {
            throw new IllegalArgumentException(
                    "Account not found!"
            );
        }

        account.withdraw(amount);
        saveAccounts();
    }

    // Transfer between Bank and Wallet accounts
    public void transfer(String from, String to,
            double amount, String date) {

        Account fromAccount = findAccount(from);
        Account toAccount = findAccount(to);

        if (fromAccount == null || toAccount == null) {
            throw new IllegalArgumentException(
                    "Account not found!"
            );
        }

        if (!fromAccount.getUserId().equals(userId)
                || !toAccount.getUserId().equals(userId)) {

            throw new IllegalArgumentException(
                    "Invalid account owner!"
            );
        }

        Transfer transfer = new Transfer(
                fromAccount, toAccount, amount, date
        );

        transfer.makeTransfer();

        saveAccounts();

        FileManager.saveData(
                "transfers.txt",
                transfer.toFileString()
        );
    }

    // Transfer from Income Balance to Bank or Wallet
    public void transferFromIncome(
            String to, double amount, String date) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be positive!"
            );
        }

        Account toAccount = findAccount(to);

        if (toAccount == null) {
            throw new IllegalArgumentException(
                    "Destination account not found!"
            );
        }

        TransactionManager transactionManager
                = new TransactionManager(userId);

        if (transactionManager.getIncomeBalance() < amount) {
            throw new IllegalArgumentException(
                    "Insufficient Income Balance!"
            );
        }

        toAccount.deposit(amount);

        saveAccounts();

        FileManager.saveData(
                "transfers.txt",
                userId + ", INCOME_BALANCE, "
                + to + ", " + amount + ", " + date
        );
    }

    public boolean deleteAccount(String name) {

        Account account = findAccount(name);

        if (account == null) {
            return false;
        }

        if (!account.getUserId().equals(userId)) {
            return false;
        }

        if (account.getBalance() != 0) {
            throw new IllegalArgumentException(
                    "Account balance must be zero before deletion!"
            );
        }

        accounts.remove(account);
        saveAccounts();

        return true;
    }

    public void saveAccounts() {

        ArrayList<String> data
                = FileManager.readData("accounts.txt");

        ArrayList<String> updatedData
                = new ArrayList<>();

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length > 0
                    && !parts[0].trim().equals(userId)) {
                updatedData.add(line);
            }
        }

        for (Account account : accounts) {
            updatedData.add(account.toFileString());
        }

        FileManager.writeAll(
                "accounts.txt", updatedData
        );
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}
