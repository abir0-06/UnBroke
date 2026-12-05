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

    public HashMap<String, Double> getExpenseByCategory() {

        HashMap<String, Double> categoryData = new HashMap<>();

        ArrayList<Transaction> transactions
                = transactionManager.getTransactions();

        for (Transaction t : transactions) {

            if (t instanceof Expense) {

                String category = t.getCategory();

                if (categoryData.containsKey(category)) {
                    categoryData.put(
                            category,
                            categoryData.get(category) + t.getAmount()
                    );
                } else {
                    categoryData.put(category, t.getAmount());
                }
            }
        }

        return categoryData;
    }
}
