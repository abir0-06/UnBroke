package com.unbroke.model;

public class Expense extends Transaction {

    private String accountName;

    public static final String INCOME_BALANCE = "INCOME_BALANCE";

    public Expense(String userId, int id, double amount,
            String category, String date, String accountName) {

        super(userId, id, amount, category, date);
        this.accountName = accountName;
    }

    public String getAccountName() {
        return accountName;
    }

    public boolean isPaidFromIncome() {
        return INCOME_BALANCE.equals(accountName);
    }

    @Override
    public String getType() {
        return "EXPENSE";
    }

    @Override
    public String toFileString() {
        return super.toFileString() + ", " + accountName;
    }
}
