package com.unbroke.management;

import com.unbroke.model.*;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class TransactionManager {

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public TransactionManager() {
        loadTransactions();
    }

    public void loadTransactions() {

        transactions.clear();

        ArrayList<String> data = FileManager.readData("transactions.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 5) {

                int id = Integer.parseInt(parts[0].trim());
                double amount = Double.parseDouble(parts[1].trim());
                String category = parts[2].trim();
                String date = parts[3].trim();
                String type = parts[4].trim();

                if (type.equals("INCOME")) {
                    transactions.add(new Income(id, amount, category, date));
                } else {
                    transactions.add(new Expense(id, amount, category, date));
                }
            }
        }
    }

    public void addTransaction(Transaction transaction) {

        transactions.add(transaction);

        FileManager.saveData(
                "transactions.txt",
                transaction.toFileString()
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

    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
