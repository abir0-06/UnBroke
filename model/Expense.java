package model;

public class Expense extends Transaction {

    private String accountName;

    public Expense(String userId, double amount, String category, String date, String accountName) {
        super(userId, amount, category, date);
        this.accountName = accountName;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + accountName;
    }

    @Override
    public String getType() {
        return "EXPENSE";
    }
}
