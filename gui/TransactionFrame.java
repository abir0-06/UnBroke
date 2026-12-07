package com.unbroke.gui;

import com.unbroke.management.TransactionManager;
import com.unbroke.management.AccountManager;
import com.unbroke.model.*;
import com.unbroke.utility.DateManager;

import javax.swing.*;
import java.awt.*;

public class TransactionFrame extends JFrame {

    private JTextField amountField;
    private JTextField categoryField;

    private JComboBox<String> typeBox;
    private JComboBox<String> accountBox;

    private JPanel accountPanel;

    private TransactionManager transactionManager;
    private AccountManager accountManager;

    private User user;

    public TransactionFrame(User user) {

        this.user = user;

        transactionManager
                = new TransactionManager(user.getUserId());

        accountManager
                = new AccountManager(user.getUserId());

        setTitle("UnBroke - Add Transaction");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        panel.add(new JLabel("Type:"));

        typeBox = new JComboBox<>(
                new String[]{"INCOME", "EXPENSE"}
        );

        panel.add(typeBox);

        panel.add(new JLabel("Amount:"));

        amountField = new JTextField();
        panel.add(amountField);

        panel.add(new JLabel("Category:"));

        categoryField = new JTextField();
        panel.add(categoryField);

        panel.add(new JLabel("Pay From:"));

        accountBox = new JComboBox<>();

        accountPanel = new JPanel(new BorderLayout());
        accountPanel.add(accountBox);

        panel.add(accountPanel);

        JButton saveButton = new JButton("Save");

        panel.add(new JLabel());
        panel.add(saveButton);

        add(panel);

        loadAccounts();

        typeBox.addActionListener(e -> {

            boolean isExpense
                    = typeBox.getSelectedItem().equals("EXPENSE");

            accountPanel.setVisible(isExpense);

            if (isExpense) {
                loadAccounts();
            }

            revalidate();
            repaint();
        });

        accountPanel.setVisible(false);

        saveButton.addActionListener(e -> saveTransaction());

        setVisible(true);
    }

    private void loadAccounts() {

        accountBox.removeAllItems();

        // Income Balance option
        accountBox.addItem(Expense.INCOME_BALANCE);

        // User's Bank and Wallet accounts
        accountManager.loadAccounts();

        for (Account account : accountManager.getAccounts()) {
            accountBox.addItem(account.getAccountName());
        }
    }

    private void saveTransaction() {

        try {

            String amountText = amountField.getText().trim();
            String category = categoryField.getText().trim();

            if (amountText.isEmpty() || category.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Fill in all fields!"
                );

                return;
            }

            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {

                JOptionPane.showMessageDialog(
                        this, "Amount must be greater than zero!"
                );

                return;
            }

            String type = (String) typeBox.getSelectedItem();

            int id = 1;

            for (Transaction t : transactionManager.getTransactions()) {

                if (t.getId() >= id) {
                    id = t.getId() + 1;
                }
            }

            String date = DateManager.getCurrentDate();

            Transaction transaction;

            if (type.equals("INCOME")) {

                transaction = new Income(
                        user.getUserId(),
                        id,
                        amount,
                        category,
                        date
                );

            } else {

                String accountName
                        = (String) accountBox.getSelectedItem();

                if (accountName == null) {

                    JOptionPane.showMessageDialog(
                            this, "Please select a payment source!"
                    );

                    return;
                }

                transaction = new Expense(
                        user.getUserId(),
                        id,
                        amount,
                        category,
                        date,
                        accountName
                );
            }

            transactionManager.addTransaction(transaction);

            JOptionPane.showMessageDialog(
                    this, "Transaction Saved Successfully!"
            );

            amountField.setText("");
            categoryField.setText("");

            loadAccounts();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Amount must be a valid number!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }
}
