package com.unbroke.management;

import com.unbroke.model.*;
import java.util.HashMap;
import java.util.ArrayList;

public class AnalyticsManager {

    private TransactionManager transactionManager;

    public AnalyticsManager(TransactionManager transactionManager) {
        this.transactionManager = transactionManager;
    }

    public double getTotalIncome() {
        return transactionManager.getTotalIncome();
    }

    public double getTotalExpense() {
        return transactionManager.getTotalExpense();
    }

    public double getBalance() {
        return transactionManager.getBalance();
    }

    // Category-wise expense data
    public HashMap<String, Double> getExpenseByCategory() {

        HashMap<String, Double> categoryData = new HashMap<>();

        ArrayList<Transaction> transactions
                = transactionManager.getTransactions();

        for (Transaction t : transactions) {

            if (t instanceof Expense) {

                String category = t.getCategory();

                categoryData.put(
                        category,
                        categoryData.getOrDefault(category, 0.0)
                        + t.getAmount()
                );
            }
        }

        return categoryData;
    }

    // Account-wise expense data
    public HashMap<String, Double> getExpenseByAccount() {

        HashMap<String, Double> accountData = new HashMap<>();

        ArrayList<Transaction> transactions
                = transactionManager.getTransactions();

        for (Transaction t : transactions) {

            if (t instanceof Expense) {

                Expense expense = (Expense) t;
                String accountName = expense.getAccountName();

                accountData.put(
                        accountName,
                        accountData.getOrDefault(accountName, 0.0)
                        + expense.getAmount()
                );
            }
        }

        return accountData;
    }
}
