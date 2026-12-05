package com.unbroke.gui;

import com.unbroke.management.BudgetManager;
import com.unbroke.model.Budget;
import com.unbroke.utility.DateManager;

import javax.swing.*;
import java.awt.*;

public class BudgetFrame extends JFrame {

    private JTextField categoryField;
    private JTextField limitField;
    private JTextField monthField;

    private BudgetManager budgetManager;

    public BudgetFrame() {

        budgetManager = new BudgetManager();

        setTitle("UnBroke - Manage Budget");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        categoryField = new JTextField();
        limitField = new JTextField();
        monthField = new JTextField(DateManager.getCurrentMonth());

        JButton saveButton = new JButton("Save Budget");

        panel.add(new JLabel("Category:"));
        panel.add(categoryField);

        panel.add(new JLabel("Monthly Limit:"));
        panel.add(limitField);

        panel.add(new JLabel("Month (yyyy-MM):"));
        panel.add(monthField);

        panel.add(new JLabel());
        panel.add(saveButton);

        add(panel);

        saveButton.addActionListener(e -> saveBudget());

        setVisible(true);
    }

    private void saveBudget() {

        try {

            String category = categoryField.getText().trim();
            double limit = Double.parseDouble(limitField.getText());
            String month = monthField.getText().trim();

            if (category.isEmpty() || limit <= 0 || month.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter valid information!");
                return;
            }

            Budget budget = new Budget(category, limit, month);

            budgetManager.addBudget(budget);

            JOptionPane.showMessageDialog(this, "Budget Saved!");

            categoryField.setText("");
            limitField.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Limit must be a number!");
        }
    }
}
