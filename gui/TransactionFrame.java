package com.unbroke.gui;

import com.unbroke.management.TransactionManager;
import com.unbroke.model.*;
import com.unbroke.utility.DateManager;

import javax.swing.*;
import java.awt.*;

public class TransactionFrame extends JFrame {

    private JTextField amountField;
    private JTextField categoryField;
    private JComboBox<String> typeBox;

    private TransactionManager transactionManager;

    public TransactionFrame() {

        transactionManager = new TransactionManager();

        setTitle("UnBroke - Add Transaction");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JLabel typeLabel = new JLabel("Type:");
        typeBox = new JComboBox<>(new String[]{"INCOME", "EXPENSE"});

        JLabel amountLabel = new JLabel("Amount:");
        amountField = new JTextField();

        JLabel categoryLabel = new JLabel("Category:");
        categoryField = new JTextField();

        JButton saveButton = new JButton("Save");

        panel.add(typeLabel);
        panel.add(typeBox);

        panel.add(amountLabel);
        panel.add(amountField);

        panel.add(categoryLabel);
        panel.add(categoryField);

        panel.add(new JLabel());
        panel.add(saveButton);

        add(panel);

        saveButton.addActionListener(e -> saveTransaction());

        setVisible(true);
    }

    private void saveTransaction() {

        try {

            double amount = Double.parseDouble(amountField.getText());

            String category = categoryField.getText().trim();

            String type = (String) typeBox.getSelectedItem();

            if (amount <= 0 || category.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter valid information!");
                return;
            }

            int id = transactionManager.getTransactions().size() + 1;

            String date = DateManager.getCurrentDate();

            Transaction transaction;

            if (type.equals("INCOME")) {
                transaction = new Income(id, amount, category, date);
            } else {
                transaction = new Expense(id, amount, category, date);
            }

            transactionManager.addTransaction(transaction);

            JOptionPane.showMessageDialog(this, "Transaction Saved!");

            amountField.setText("");
            categoryField.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Amount must be a number!");
        }
    }
}
