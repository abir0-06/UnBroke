package model;

public class Wallet extends Account {

    public Wallet(String userId, String accountName, double balance, String extra) {
        super(userId, accountName, balance, extra);
    }

    @Override
    public String getAccounttype() {
        return "WALLET";
    }

}
