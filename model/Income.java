package com.unbroke.model;

public class Income extends Transaction {

    public Income(String userId, int id, double amount,
            String category, String date) {

        super(userId, id, amount, category, date);
    }

    @Override
    public String getType() {
        return "INCOME";
    }
}
