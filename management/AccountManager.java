package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class AccountManager {

    private ArrayList<Account> accounts = new ArrayList<>();

    public AccountManager() {
        loadAccounts();
    }

    public void loadAccounts() {

        accounts.clear();

        ArrayList<String> data = FileManager.readData("accounts.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 4) {

                String name = parts[0].trim();
                double balance = Double.parseDouble(parts[1].trim());
                String type = parts[2].trim();
                String extra = parts[3].trim();

                if (type.equals("BANK")) {
                    accounts.add(new BankAccount(name, balance, extra));
                } else {
                    accounts.add(new Wallet(name, balance, extra));
                }
            }
        }
    }

    public void addAccount(Account account) {

        accounts.add(account);
        saveAccounts();
    }

    public Account findAccount(String name) {

        for (Account account : accounts) {
            if (account.getAccountName().equalsIgnoreCase(name)) {
                return account;
            }
        }

        return null;
    }

    public void deposit(String name, double amount) {

        Account account = findAccount(name);

        if (account != null) {
            account.deposit(amount);
            saveAccounts();
        }
    }

    public void withdraw(String name, double amount) {

        Account account = findAccount(name);

        if (account != null) {
            account.withdraw(amount);
            saveAccounts();
        }
    }

    public void transfer(String from, String to, double amount, String date) {

        Account fromAccount = findAccount(from);
        Account toAccount = findAccount(to);

        if (fromAccount == null || toAccount == null) {
            throw new IllegalArgumentException("Account not found!");
        }

        Transfer transfer = new Transfer(fromAccount, toAccount, amount, date);

        transfer.makeTransfer();

        saveAccounts();

        FileManager.saveData("transfers.txt", transfer.toFileString());
    }

    public void saveAccounts() {

        ArrayList<String> data = new ArrayList<>();

        for (Account account : accounts) {
            data.add(account.toFileString());
        }

        FileManager.writeAll("accounts.txt", data);
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}
