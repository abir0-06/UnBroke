package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public abstract class Transaction implements FileStorable {

    private int id;
    private double amount;
    private String category;
    private String date;

    public Transaction(int id, double amount, String category, String date) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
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

    public String toFileString() {
        return id + ", " + amount + ", " + category + ", " + date + ", " + getType();
    }

}
