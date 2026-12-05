package com.unbroke.model;

public class Wallet extends Account {

    private String walletType;

    public Wallet(String accountName, double balance, String walletType) {
        super(accountName, balance);
        this.walletType = walletType;
    }

    public String getWalletType() {
        return walletType;
    }

    @Override
    public String getAccountType() {
        return "WALLET";
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + walletType;
    }

    public String toFileStirng() {
        return super.toFileString();
    }
}
