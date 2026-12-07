package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public abstract class Transaction implements FileStorable {

    private String userId;
    private int id;
    private double amount;
    private String category;
    private String date;

    public Transaction(String userId, int id, double amount,
            String category, String date) {

        this.userId = userId;
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getUserId() {
        return userId;
    }

    public int getId() {
        return id;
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
        return userId + ", " + id + ", " + amount + ", "
                + category + ", " + date + ", " + getType();
    }
}
