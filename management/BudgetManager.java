package com.unbroke.management;

import com.unbroke.model.Budget;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class BudgetManager {

    private ArrayList<Budget> budgets = new ArrayList<>();
    private String userId;

    public BudgetManager(String userId) {
        this.userId = userId;
        loadBudgets();
    }

    public void loadBudgets() {
        budgets.clear();

        ArrayList<String> data = FileManager.readData("budgets.txt");

        for (String line : data) {
            String[] parts = line.split(",");

            if (parts.length >= 4) {
                String ownerId = parts[0].trim();

                if (!ownerId.equals(userId)) {
                    continue;
                }

                String category = parts[1].trim();
                double amount = Double.parseDouble(parts[2].trim());
                String month = parts[3].trim();

                budgets.add(new Budget(
                        ownerId, category, amount, month
                ));
            }
        }
    }

    public void addBudget(Budget budget) {

        if (!budget.getUserId().equals(userId)) {
            throw new IllegalArgumentException(
                    "Invalid budget owner!"
            );
        }

        if (budget.getAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Budget amount must be positive!"
            );
        }

        for (Budget existing : budgets) {
            if (existing.getCategory().equalsIgnoreCase(
                    budget.getCategory())
                    && existing.getMonth().equalsIgnoreCase(
                            budget.getMonth())) {

                throw new IllegalArgumentException(
                        "Budget already exists for this category and month!"
                );
            }
        }

        budgets.add(budget);
        saveBudgets();
    }

    public void saveBudgets() {

        ArrayList<String> data
                = FileManager.readData("budgets.txt");

        ArrayList<String> updatedData = new ArrayList<>();

        for (String line : data) {
            String[] parts = line.split(",");

            if (parts.length > 0
                    && !parts[0].trim().equals(userId)) {
                updatedData.add(line);
            }
        }

        for (Budget budget : budgets) {
            updatedData.add(budget.toFileString());
        }

        FileManager.writeAll("budgets.txt", updatedData);
    }

    public ArrayList<Budget> getBudgets() {
        return budgets;
    }
}
