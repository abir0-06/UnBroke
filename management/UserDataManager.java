package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;

import java.util.ArrayList;

public class UserDataManager {

    // Get all accounts belonging to a specific user
    public ArrayList<Account> getUserAccounts(String userId) {

        ArrayList<Account> accounts = new ArrayList<>();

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

        return accounts;
    }

    // Get all transactions belonging to a specific user
    public ArrayList<Transaction> getUserTransactions(String userId) {

        ArrayList<Transaction> transactions
                = new ArrayList<>();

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

                double amount
                        = Double.parseDouble(parts[2].trim());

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

        return transactions;
    }

    // Get total income of a specific user
    public double getUserIncome(String userId) {

        double total = 0;

        for (Transaction transaction
                : getUserTransactions(userId)) {

            if (transaction instanceof Income) {
                total += transaction.getAmount();
            }
        }

        return total;
    }

    // Get total expense of a specific user
    public double getUserExpense(String userId) {

        double total = 0;

        for (Transaction transaction
                : getUserTransactions(userId)) {

            if (transaction instanceof Expense) {
                total += transaction.getAmount();
            }
        }

        return total;
    }

    // Get total account balance of a specific user
    public double getUserAccountBalance(String userId) {

        double total = 0;

        for (Account account : getUserAccounts(userId)) {
            total += account.getBalance();
        }

        return total;
    }

    // Get all registered users
    public ArrayList<String> getAllUsers() {

        return FileManager.readData("users.txt");
    }
}
