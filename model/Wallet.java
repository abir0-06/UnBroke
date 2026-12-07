package com.unbroke.model;

public class Wallet extends Account {

    private String walletType;

    public Wallet(String userId, String accountName,
            double balance, String walletType) {

        super(userId, accountName, balance);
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
        return super.toFileString() + ", " + walletType;
    }
}
