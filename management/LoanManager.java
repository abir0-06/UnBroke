package com.unbroke.management;

import com.unbroke.model.Loan;
import com.unbroke.utility.FileManager;

import java.util.ArrayList;

public class LoanManager {

    private ArrayList<Loan> loans = new ArrayList<>();
    private String userId;

    public LoanManager(String userId) {
        this.userId = userId;
        loadLoans();
    }

    public void loadLoans() {

        loans.clear();

        ArrayList<String> data
                = FileManager.readData("loans.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 6) {

                String ownerId = parts[0].trim();

                if (!ownerId.equals(userId)) {
                    continue;
                }

                String personName = parts[1].trim();
                double amount = Double.parseDouble(parts[2].trim());
                double paidAmount = Double.parseDouble(parts[3].trim());
                String type = parts[4].trim();
                String dueDate = parts[5].trim();

                Loan loan = new Loan(
                        ownerId,
                        personName,
                        amount,
                        type,
                        dueDate
                );

                if (paidAmount > 0) {
                    loan.makeRepayment(paidAmount);
                }

                loans.add(loan);
            }
        }
    }

    public void addLoan(Loan loan) {

        if (!loan.getUserId().equals(userId)) {
            throw new IllegalArgumentException(
                    "Invalid loan owner!"
            );
        }

        if (loan.getAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Loan amount must be positive!"
            );
        }

        loans.add(loan);

        saveLoans();
    }

    public void makeRepayment(int index, double payment) {

        if (index < 0 || index >= loans.size()) {
            throw new IllegalArgumentException(
                    "Invalid loan!"
            );
        }

        Loan loan = loans.get(index);

        loan.makeRepayment(payment);

        saveLoans();
    }

    public void saveLoans() {

        ArrayList<String> data
                = FileManager.readData("loans.txt");

        ArrayList<String> updatedData = new ArrayList<>();

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length > 0
                    && !parts[0].trim().equals(userId)) {

                updatedData.add(line);
            }
        }

        for (Loan loan : loans) {
            updatedData.add(loan.toFileString());
        }

        FileManager.writeAll("loans.txt", updatedData);
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }
}
