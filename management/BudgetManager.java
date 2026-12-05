package com.unbroke.management;

import com.unbroke.model.Budget;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class BudgetManager {

    private ArrayList<Budget> budgets = new ArrayList<>();

    public BudgetManager() {
        loadBudgets();
    }

    public void loadBudgets() {

        budgets.clear();

        ArrayList<String> data = FileManager.readData("budgets.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 3) {

                String category = parts[0].trim();
                double limit = Double.parseDouble(parts[1].trim());
                String month = parts[2].trim();

                budgets.add(new Budget(category, limit, month));
            }
        }
    }

    public void addBudget(Budget budget) {

        budgets.add(budget);

        FileManager.saveData("budgets.txt", budget.toFileString());
    }

    public Budget findBudget(String category, String month) {

        for (Budget budget : budgets) {

            if (budget.getCategory().equalsIgnoreCase(category)
                    && budget.getMonth().equals(month)) {

                return budget;
            }
        }

        return null;
    }

    public boolean isBudgetExceeded(String category, String month, double spent) {

        Budget budget = findBudget(category, month);

        if (budget == null) {
            return false;
        }

        return budget.isExceeded(spent);
    }

    public ArrayList<Budget> getBudgets() {
        return budgets;
    }
}
