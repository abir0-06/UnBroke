package com.unbroke.model;

public class Income extends Transaction {

    public Income(int id, double amount, String category, String date) {
        super(id, amount, category, date);
    }

    @Override
    public String getType() {
        return "INCOME";
    }

}
