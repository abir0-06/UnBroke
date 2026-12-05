package com.unbroke.model;

public class Expense extends Transaction {

    public Expense(int id, double amount, String category, String date) {
        super(id, amount, category, date);
    }

    @Override
    public String getType() {
        return "EXPENSE";
    }

}
