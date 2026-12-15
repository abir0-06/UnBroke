package model;

public class Income extends Transaction {

    public Income(String userId, double amount, String category, String date) {
        super(userId, amount, category, date);
    }

    @Override
    public String getType() {
        return "INCOME";
    }

}
