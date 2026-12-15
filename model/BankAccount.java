package model;

public class BankAccount extends Account {

    public BankAccount(String userId, String accountName, double balance, String extra) {
        super(userId, accountName, balance, extra);
    }

    @Override
    public String getAccounttype() {
        return "BANK";
    }

}
