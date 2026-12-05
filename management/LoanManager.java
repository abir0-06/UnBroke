package com.unbroke.management;

import com.unbroke.model.Loan;
import com.unbroke.utility.FileManager;
import java.util.ArrayList;

public class LoanManager {

    private ArrayList<Loan> loans = new ArrayList<>();

    public LoanManager() {
        loadLoans();
    }

    public void loadLoans() {

        loans.clear();

        ArrayList<String> data = FileManager.readData("loans.txt");

        for (String line : data) {

            String[] parts = line.split(",");

            if (parts.length >= 5) {

                String personName = parts[0].trim();
                double amount = Double.parseDouble(parts[1].trim());
                double paidAmount = Double.parseDouble(parts[2].trim());
                String type = parts[3].trim();
                String dueDate = parts[4].trim();

                Loan loan = new Loan(personName, amount, type, dueDate);

                if (paidAmount > 0) {
                    loan.makeRepayment(paidAmount);
                }

                loans.add(loan);
            }
        }
    }

    public void addLoan(Loan loan) {

        loans.add(loan);

        saveLoans();
    }

    public void makeRepayment(int index, double payment) {

        if (index < 0 || index >= loans.size()) {
            throw new IllegalArgumentException("Invalid loan!");
        }

        Loan loan = loans.get(index);

        loan.makeRepayment(payment);

        saveLoans();
    }

    public void saveLoans() {

        ArrayList<String> data = new ArrayList<>();

        for (Loan loan : loans) {
            data.add(loan.toFileString());
        }

        FileManager.writeAll("loans.txt", data);
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }
}
