package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;

import java.util.ArrayList;

public class TransactionManager {

    private ArrayList<Transaction> transactions = new ArrayList<>();
    private String userId;

    public TransactionManager(String userId) {
        this.userId = userId;
        loadTransactions();
    }

    public void loadTransactions() {

        transactions.clear();

        ArrayList<String> data
                = FileManager.readData("transactions.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 6) {

                String ownerId = parts[0].trim();

                if (!ownerId.equals(userId)) {
                    continue;
                }

                int id = Integer.parseInt(parts[1].trim());
                double amount = Double.parseDouble(parts[2].trim());

                String category = parts[3].trim();
                String date = parts[4].trim();
                String type = parts[5].trim();

                if (type.equals("INCOME")) {

                    transactions.add(
                            new Income(
                                    ownerId, id, amount, category, date
                            )
                    );

                } else if (type.equals("EXPENSE")) {

                    String accountName = "Unknown";

                    if (parts.length >= 7) {
                        accountName = parts[6].trim();
                    }

                    transactions.add(
                            new Expense(
                                    ownerId,
                                    id,
                                    amount,
                                    category,
                                    date,
                                    accountName
                            )
                    );
                }
            }
        }
    }

    public void addTransaction(Transaction transaction) {

        if (!transaction.getUserId().equals(userId)) {
            throw new IllegalArgumentException(
                    "Invalid transaction owner!"
            );
        }

        if (transaction instanceof Expense) {

            Expense expense = (Expense) transaction;

            if (expense.isPaidFromIncome()) {

                if (getIncomeBalance() < expense.getAmount()) {
                    throw new IllegalArgumentException(
                            "Insufficient Income Balance!"
                    );
                }

            } else {

                AccountManager accountManager
                        = new AccountManager(userId);

                Account account
                        = accountManager.findAccount(
                                expense.getAccountName()
                        );

                if (account == null) {
                    throw new IllegalArgumentException(
                            "Account not found!"
                    );
                }

                accountManager.withdraw(
                        expense.getAccountName(),
                        expense.getAmount()
                );
            }
        }

        transactions.add(transaction);
        saveTransactions();
    }

    public void saveTransactions() {

        ArrayList<String> data
                = FileManager.readData("transactions.txt");

        ArrayList<String> updatedData
                = new ArrayList<>();

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length > 0
                    && !parts[0].trim().equals(userId)) {

                updatedData.add(line);
            }
        }

        for (Transaction transaction : transactions) {
            updatedData.add(transaction.toFileString());
        }

        FileManager.writeAll(
                "transactions.txt", updatedData
        );
    }

    public double getTotalIncome() {

        double total = 0;

        for (Transaction t : transactions) {

            if (t instanceof Income) {
                total += t.getAmount();
            }
        }

        return total;
    }

    public double getTotalExpense() {

        double total = 0;

        for (Transaction t : transactions) {

            if (t instanceof Expense) {
                total += t.getAmount();
            }
        }

        return total;
    }

    // Income remaining after expenses paid directly from income
    public double getIncomeBalance() {

        double balance = getTotalIncome();

        // Subtract expenses paid directly from Income Balance
        for (Transaction t : transactions) {

            if (t instanceof Expense) {

                Expense expense = (Expense) t;

                if (expense.isPaidFromIncome()) {
                    balance -= expense.getAmount();
                }
            }
        }

        // Subtract transfers from Income Balance to Bank/Wallet
        ArrayList<String> transfers
                = FileManager.readData("transfers.txt");

        for (String line : transfers) {

            String[] parts = line.split(",");

            if (parts.length >= 5
                    && parts[0].trim().equals(userId)
                    && parts[1].trim().equals("INCOME_BALANCE")) {

                double amount
                        = Double.parseDouble(parts[3].trim());

                balance -= amount;
            }
        }

        return balance;
    }

    // Overall income minus all expenses
    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
