package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public abstract class Account implements FileStorable {

    private String accountName;
    private double balance;

    public Account(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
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
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive!");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        balance = balance - amount;
    }

    public abstract String getAccountType();

    @Override
    public String toFileString() {
        return accountName + ", " + balance + ", " + getAccountType();
    }

}
