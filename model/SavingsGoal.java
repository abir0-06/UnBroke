package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public class SavingsGoal implements FileStorable {

    private String goalName;
    private double targetAmount;
    private double savedAmount;

    public SavingsGoal(String goalName, double targetAmount) {
        if (targetAmount <= 0) {
            throw new IllegalArgumentException("Target must be positive!");
        }

        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.savedAmount = 0;
    }

    public String getGoalName() {
        return goalName;
    }

    public double getTargetAmount() {
        return targetAmount;
    }

    public double getSavedAmount() {
        return savedAmount;
    }

    public void addSavings(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive!");
        }

        savedAmount += amount;
    }

    public double getProgress() {
        return (savedAmount / targetAmount) * 100;
    }

    public boolean isCompleted() {
        return savedAmount >= targetAmount;
    }

    @Override
    public String toFileString() {
        return goalName + ", " + targetAmount + ", " + savedAmount;
    }
}
