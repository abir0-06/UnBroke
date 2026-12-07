package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public abstract class Account implements FileStorable {

    private String userId;
    private String accountName;
    private double balance;

    public Account(String userId, String accountName, double balance) {
        this.userId = userId;
        this.accountName = accountName;
        this.balance = balance;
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

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive!");
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive!");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        balance -= amount;
    }

    public abstract String getAccountType();

    @Override
    public String toFileString() {
        return userId + ", " + accountName + ", "
                + balance + ", " + getAccountType();
    }
}
