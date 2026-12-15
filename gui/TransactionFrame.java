package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import model.*;
import management.*;
import exception.InsufficientBalanceException;

public class TransactionFrame extends JFrame {

    private User user;
    private TransactionManager transactionManager;
    private AccountManager accountManager;

    private JTextField amountField;
    private JComboBox<String> typeBox;
    private JComboBox<String> categoryBox;
    private JComboBox<String> accountBox;
    private JTextArea displayArea;

    public TransactionFrame(User user) {

        this.user = user;

        transactionManager = new TransactionManager(user.getUserId());
        accountManager = new AccountManager(user.getUserId());

        GUIStyle.styleFrame(this, "Manage Transactions");

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        typeBox = new JComboBox<>(new String[]{"INCOME", "EXPENSE"});

        categoryBox = new JComboBox<>(new String[]{
            "Salary", "Freelance", "Business", "Allowance",
            "Gift", "Other Income", "Food", "Transport",
            "Rent", "Bills", "Shopping", "Education",
            "Health", "Entertainment", "Other"
        });

        accountBox = new JComboBox<>();
        amountField = new JTextField();

        JButton addButton = new JButton("Add Transaction");
        JButton refreshButton = new JButton("Refresh");

        displayArea = new JTextArea(12, 35);
        displayArea.setEditable(false);

        panel.add(new JLabel("Transaction Type:"));
        panel.add(typeBox);

        panel.add(new JLabel("Category:"));
        panel.add(categoryBox);

        panel.add(new JLabel("Amount:"));
        panel.add(amountField);

        panel.add(new JLabel("Account (for Expense):"));
        panel.add(accountBox);

        panel.add(addButton);
        panel.add(refreshButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> addTransaction());
        refreshButton.addActionListener(e -> refreshTransactions());

        typeBox.addActionListener(e -> updateCategories());

        loadAccounts();
        updateCategories();
        refreshTransactions();
    }

    private void loadAccounts() {

        accountManager.loadAccounts();
        accountBox.removeAllItems();

        ArrayList<Account> accounts = accountManager.getAccounts();

        for (int i = 0; i < accounts.size(); i++) {
            accountBox.addItem(accounts.get(i).getAccountName());
        }
    }

    private void updateCategories() {

        categoryBox.removeAllItems();

        String type = (String) typeBox.getSelectedItem();

        if (type.equals("INCOME")) {
            String[] categories = {
                "Salary", "Freelance", "Business",
                "Allowance", "Gift", "Other Income"
            };

            for (int i = 0; i < categories.length; i++) {
                categoryBox.addItem(categories[i]);
            }

        } else {
            String[] categories = {
                "Food", "Transport", "Rent", "Bills",
                "Shopping", "Education", "Health",
                "Entertainment", "Other"
            };

            for (int i = 0; i < categories.length; i++) {
                categoryBox.addItem(categories[i]);
            }
        }
    }

    private void addTransaction() {

        try {
            double amount = Double.parseDouble(amountField.getText());

            String type = (String) typeBox.getSelectedItem();
            String category = (String) categoryBox.getSelectedItem();

            if (type.equals("INCOME")) {

                transactionManager.addIncome(amount, category);

            } else {

                String account = (String) accountBox.getSelectedItem();

                if (account == null) {
                    throw new IllegalArgumentException(
                            "Create an account first."
                    );
                }

                transactionManager.addExpense(
                        amount, category, account
                );
            }

            JOptionPane.showMessageDialog(
                    this, "Transaction added successfully!"
            );

            amountField.setText("");
            refreshTransactions();

        } catch (InsufficientBalanceException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshTransactions() {

        displayArea.setText("");

        ArrayList<Transaction> transactions
                = transactionManager.getTransactions();

        for (int i = 0; i < transactions.size(); i++) {

            Transaction t = transactions.get(i);

            displayArea.append(
                    t.getType()
                    + " | " + t.getCategory()
                    + " | Amount: " + t.getAmount()
                    + " | Date: " + t.getDate()
            );

            if (t instanceof Expense) {
                Expense expense = (Expense) t;
                displayArea.append(
                        " | Account: " + expense.getAccountName()
                );
            }

            displayArea.append("\n");
        }
    }
}
