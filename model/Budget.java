package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public class Budget implements FileStorable {

    private String userId;
    private String category;
    private double amount;
    private String month;

    public Budget(String userId, String category,
            double amount, String month) {
        this.userId = userId;
        this.category = category;
        this.amount = amount;
        this.month = month;
    }

    public String getUserId() {
        return userId;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getMonth() {
        return month;
    }

    @Override
    public String toFileString() {
        return userId + ", " + category + ", "
                + amount + ", " + month;
    }
}
