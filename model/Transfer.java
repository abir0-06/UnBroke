package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public class Transfer implements FileStorable {

    private Account fromAccount;
    private Account toAccount;
    private double amount;
    private String date;

    public Transfer(Account fromAccount, Account toAccount,
            double amount, String date) {

        if (fromAccount == null || toAccount == null) {
            throw new IllegalArgumentException(
                    "Account cannot be null!"
            );
        }

        if (!fromAccount.getUserId().equals(toAccount.getUserId())) {
            throw new IllegalArgumentException(
                    "Cannot transfer between different users!"
            );
        }

        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.date = date;
    }

    public void makeTransfer() {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Invalid transfer amount!"
            );
        }

        if (fromAccount == toAccount) {
            throw new IllegalArgumentException(
                    "Same account!"
            );
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }

    @Override
    public String toFileString() {

        return fromAccount.getUserId() + ", "
                + fromAccount.getAccountName() + ", "
                + toAccount.getAccountName() + ", "
                + amount + ", " + date;
    }
}
