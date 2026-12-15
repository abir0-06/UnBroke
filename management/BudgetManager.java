package management;

import model.Budget;
import utility.FileManager;
import java.util.*;

public class BudgetManager {

    private String userId;

    public BudgetManager(String userId) {
        this.userId = userId;
    }

    public void setBudget(String category, double limit) {

        Budget budget = new Budget(userId, category, limit);

        ArrayList<String> data = FileManager.readData("budgets.txt");
        ArrayList<String> updatedData = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            String line = data.get(i);
            String[] parts = line.split(",", -1);
            if ((parts.length == 3) && (!(parts[0].trim().equals(userId))
                    && (parts[1].trim().equals(category)))) {

                updatedData.add(line);
            }
        }

        updatedData.add(budget.toFileString());
        FileManager.writeAll("budgets.txt", updatedData);
    }

    public ArrayList<Budget> getBudgets() {

        ArrayList<Budget> budgets = new ArrayList<>();
        ArrayList<String> data = FileManager.readData("budgets.txt");

        for (int i = 0; i < data.size(); i++) {

            String line = data.get(i);
            String[] parts = line.split(",", -1);

            if (parts.length == 3 && parts[0].trim().equals(userId)) {

                String category = parts[1].trim();
                double limit = Double.parseDouble(parts[2].trim());
                budgets.add(new Budget(userId, category, limit));
            }
        }
        return budgets;
    }

    public void deleteBudget(String category) {

        ArrayList<String> data = FileManager.readData("budgets.txt");

        ArrayList<String> updatedData = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            String line = data.get(i);
            String[] parts = line.split(",", -1);
            if ((parts.length == 3) && (!(parts[0].trim().equals(userId))
                    && (parts[1].trim().equals(category)))) {

                updatedData.add(line);
            }
        }
        FileManager.writeAll("budgets.txt", updatedData);
    }
}
