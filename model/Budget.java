package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public class Budget implements FileStorable {

    private String category;
    private double limit;
    private String month;

    public Budget(String category, double limit, String month) {
        this.category = category;
        this.limit = limit;
        this.month = month;
    }

    public String getCategory() {
        return category;
    }

    public double getLimit() {
        return limit;
    }

    public String getMonth() {
        return month;
    }

    public boolean isExceeded(double spent) {
        return spent > limit;
    }

    @Override
    public String toFileString() {
        return category + ", " + limit + ", " + month;
    }

}
