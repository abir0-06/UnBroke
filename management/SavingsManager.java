package com.unbroke.management;

import com.unbroke.model.SavingsGoal;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class SavingsManager {

    private ArrayList<SavingsGoal> goals = new ArrayList<>();

    public SavingsManager() {
        loadGoals();
    }

    public void loadGoals() {

        goals.clear();

        ArrayList<String> data = FileManager.readData("savings.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 3) {

                String name = parts[0].trim();
                double target = Double.parseDouble(parts[1].trim());
                double saved = Double.parseDouble(parts[2].trim());

                SavingsGoal goal = new SavingsGoal(name, target);

                if (saved > 0) {
                    goal.addSavings(saved);
                }

                goals.add(goal);
            }
        }
    }

    public void addGoal(SavingsGoal goal) {

        goals.add(goal);

        saveGoals();
    }

    public void addSavings(int index, double amount) {

        if (index < 0 || index >= goals.size()) {
            throw new IllegalArgumentException("Invalid savings goal!");
        }

        goals.get(index).addSavings(amount);

        saveGoals();
    }

    public void saveGoals() {

        ArrayList<String> data = new ArrayList<>();

        for (SavingsGoal goal : goals) {
            data.add(goal.toFileString());
        }

        FileManager.writeAll("savings.txt", data);
    }

    public ArrayList<SavingsGoal> getGoals() {
        return goals;
    }
}
