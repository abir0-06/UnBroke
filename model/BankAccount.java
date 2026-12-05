package com.unbroke.model;

public class BankAccount extends Account {

    private String bankName;

    public BankAccount(String accountName, double balance, String bankName) {
        super(accountName, balance);
        this.bankName = bankName;
    }

    public String getBankName() {
        return bankName;
    }

    @Override
    public String getAccountType() {
        return "BANK";
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + bankName;
    }
}
