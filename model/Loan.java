package com.unbroke.model;

import com.unbroke.interfacepkg.FileStorable;

public class Loan implements FileStorable {

    private String userId;
    private String personName;
    private double amount;
    private double paidAmount;
    private String type;
    private String dueDate;

    public Loan(String userId, String personName,
            double amount, String type, String dueDate) {

        this.userId = userId;
        this.personName = personName;
        this.amount = amount;
        this.type = type;
        this.dueDate = dueDate;
        this.paidAmount = 0;
    }

    public String getUserId() {
        return userId;
    }

    public String getPersonName() {
        return personName;
    }

    public double getAmount() {
        return amount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getRemainingAmount() {
        return amount - paidAmount;
    }

    public String getType() {
        return type;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void makeRepayment(double payment) {

        if (payment <= 0) {
            throw new IllegalArgumentException(
                    "Invalid payment amount!"
            );
        }

        if (payment > getRemainingAmount()) {
            throw new IllegalArgumentException(
                    "Payment exceeds remaining loan!"
            );
        }

        paidAmount += payment;
    }

    @Override
    public String toFileString() {

        return userId + ", " + personName + ", "
                + amount + ", " + paidAmount + ", "
                + type + ", " + dueDate;
    }
}
