package management;

import model.*;
import utility.FileManager;
import exception.InsufficientBalanceException;
import java.util.*;
import java.time.*;

public class TransactionManager {

    private String userId;
    private AccountManager accountManager;

    public TransactionManager(String userId) {
        this.userId = userId;
        accountManager = new AccountManager(userId);
    }

    public void addIncome(double amount, String category) {
        Income income = new Income(userId, amount, category, LocalDate.now().toString());
        FileManager.saveData("transactions.txt", income.toFileString());
    }

    public void addExpense(double amount, String category, String accountName)
            throws InsufficientBalanceException {

        accountManager.withdraw(accountName, amount);
        Expense expense = new Expense(userId, amount, category, LocalDate.now().toString(), accountName);
        FileManager.saveData("transactions.txt", expense.toFileString());
    }

    public ArrayList<Transaction> getTransactions() {

        ArrayList<Transaction> transactions = new ArrayList<>();
        ArrayList<String> data = FileManager.readData("transactions.txt");

        for (int i = 0; i < data.size(); i++) {
            String line = data.get(i);
            String[] parts = line.split(",", -1);

            if (parts.length >= 5 && parts[0].trim().equals(userId)) {

                double amount = Double.parseDouble(parts[1].trim());
                String category = parts[2].trim();
                String date = parts[3].trim();
                String type = parts[4].trim();

                if (type.equals("INCOME")) {
                    transactions.add(new Income(userId, amount, category, date));
                } else if (type.equals("EXPENSE") && parts.length == 6) {
                    transactions.add(new Expense(userId, amount, category, date, parts[5].trim()));
                }
            }
        }
        return transactions;
    }

    public double getTotalIncome() {

        double total = 0;
        ArrayList<Transaction> transactions = getTransactions();

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            if (t instanceof Income) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getTotalExpense() {

        double total = 0;
        ArrayList<Transaction> transactions = getTransactions();

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);

            if (t instanceof Expense) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getMonthlyIncome() {

        double total = 0;

        String currentMonth = YearMonth.now().toString();

        ArrayList<Transaction> transactions = getTransactions();

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);

            if (t instanceof Income && t.getDate().startsWith(currentMonth)) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getMonthlyExpense() {

        double total = 0;
        String currentMonth = YearMonth.now().toString();
        ArrayList<Transaction> transactions = getTransactions();

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);

            if (t instanceof Expense && t.getDate().startsWith(currentMonth)) {
                total += t.getAmount();
            }
        }
        return total;
    }
}
