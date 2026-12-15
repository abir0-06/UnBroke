package model;

import interfacepkg.FileStorable;
import exception.InsufficientBalanceException;

public abstract class Account implements FileStorable {

    private String userId;
    private String accountName;
    private double balance;
    private String extra;

    public Account(String userId, String accountName, double balance, String extra) {
        this.userId = userId;
        this.accountName = accountName;
        this.balance = balance;
        this.extra = extra;
    }

    public String getUserId() {
        return userId;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public String getExtra() {
        return extra;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        balance = balance + amount;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance = balance - amount;
    }

    public abstract String getAccounttype();

    @Override
    public String toFileString() {
        return userId + "," + accountName + "," + balance + "," + getAccounttype() + "," + extra;
    }

}
