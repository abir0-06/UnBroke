package model;

import interfacepkg.FileStorable;

public abstract class Transaction implements FileStorable {

    private String userId;
    private double amount;
    private String category;
    private String date;

    public Transaction(String userId, double amount, String category, String date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        this.userId = userId;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getUserId() {
        return userId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    public abstract String getType();

    @Override
    public String toFileString() {
        return userId + "," + amount + "," + category + "," + date + "," + getType();
    }
}
