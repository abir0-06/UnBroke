package model;

import interfacepkg.FileStorable;

public class Budget implements FileStorable {

    private String userId;
    private String category;
    private double monthlyLimit;

    public Budget(String userId, String category, double monthlyLimit) {

        if (monthlyLimit <= 0) {
            throw new IllegalArgumentException("Budget must be positive!");
        }
        this.userId = userId;
        this.category = category;
        this.monthlyLimit = monthlyLimit;
    }

    public String getUserId() {
        return userId;
    }

    public String getCategory() {
        return category;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    @Override
    public String toFileString() {
        return userId + "," + category + "," + monthlyLimit;
    }

}
