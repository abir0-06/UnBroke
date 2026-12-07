package com.unbroke.gui;

import com.unbroke.management.BudgetManager;
import com.unbroke.management.TransactionManager;
import com.unbroke.model.*;

import com.unbroke.utility.DateManager;

import javax.swing.*;
import java.awt.*;

public class BudgetFrame extends JFrame {

    private JTextField categoryField;
    private JTextField limitField;
    private JTextField monthField;

    private BudgetManager budgetManager;
    private TransactionManager transactionManager;

    private JPanel budgetListPanel;

    private User user;

    public BudgetFrame(User user) {

        this.user = user;

        budgetManager = new BudgetManager(user.getUserId());
        transactionManager = new TransactionManager(user.getUserId());

        setTitle("UnBroke - Manage Budget");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Budget Form
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        categoryField = new JTextField();
        limitField = new JTextField();
        monthField = new JTextField(DateManager.getCurrentMonth());

        JButton saveButton = new JButton("Save Budget");

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Monthly Limit:"));
        formPanel.add(limitField);

        formPanel.add(new JLabel("Month (yyyy-MM):"));
        formPanel.add(monthField);

        formPanel.add(new JLabel());
        formPanel.add(saveButton);

        // Budget List
        budgetListPanel = new JPanel();
        budgetListPanel.setLayout(
                new BoxLayout(budgetListPanel, BoxLayout.Y_AXIS)
        );

        JScrollPane scrollPane = new JScrollPane(budgetListPanel);

        JLabel titleLabel = new JLabel("Budget Overview");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel listContainer = new JPanel(new BorderLayout(5, 5));
        listContainer.add(titleLabel, BorderLayout.NORTH);
        listContainer.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(listContainer, BorderLayout.CENTER);

        add(mainPanel);

        saveButton.addActionListener(e -> saveBudget());

        refreshBudgetList();

        setVisible(true);
    }

    private void saveBudget() {

        try {

            String category = categoryField.getText().trim();
            double limit = Double.parseDouble(
                    limitField.getText().trim()
            );
            String month = monthField.getText().trim();

            if (category.isEmpty() || limit <= 0 || month.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter valid information!"
                );

                return;
            }

            Budget budget = new Budget(
                    user.getUserId(),
                    category,
                    limit,
                    month
            );

            budgetManager.addBudget(budget);

            JOptionPane.showMessageDialog(
                    this,
                    "Budget Saved!"
            );

            categoryField.setText("");
            limitField.setText("");

            refreshBudgetList();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Limit must be a valid number!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void refreshBudgetList() {

        budgetManager.loadBudgets();
        transactionManager.loadTransactions();

        budgetListPanel.removeAll();

        for (Budget budget : budgetManager.getBudgets()) {

            double spent = 0;

            for (Transaction transaction
                    : transactionManager.getTransactions()) {

                if (transaction instanceof Expense) {

                    Expense expense = (Expense) transaction;

                    if (expense.getCategory().equalsIgnoreCase(
                            budget.getCategory())
                            && expense.getDate().startsWith(
                                    budget.getMonth())) {

                        spent += expense.getAmount();
                    }
                }
            }

            double remaining = budget.getAmount() - spent;

            // Budget Card
            JPanel card = new JPanel();

            card.setLayout(
                    new BoxLayout(card, BoxLayout.Y_AXIS)
            );

            card.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(Color.GRAY),
                            BorderFactory.createEmptyBorder(
                                    10, 10, 10, 10
                            )
                    )
            );

            card.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 130)
            );

            JLabel categoryLabel = new JLabel(
                    budget.getCategory()
                    + " (" + budget.getMonth() + ")"
            );

            categoryLabel.setFont(
                    new Font("Arial", Font.BOLD, 16)
            );

            JLabel amountLabel = new JLabel(
                    "Limit: ৳" + String.format("%.2f",
                            budget.getAmount())
                    + "     Spent: ৳" + String.format("%.2f", spent)
            );

            JProgressBar progressBar
                    = new JProgressBar(0, 100);

            int progress = (int) Math.min(
                    100,
                    (spent / budget.getAmount()) * 100
            );

            progressBar.setValue(progress);
            progressBar.setStringPainted(true);
            progressBar.setString(progress + "%");

            JLabel remainingLabel;

            if (remaining < 0) {

                remainingLabel = new JLabel(
                        "Exceeded by: ৳"
                        + String.format("%.2f", Math.abs(remaining))
                );

                remainingLabel.setForeground(Color.RED);

            } else {

                remainingLabel = new JLabel(
                        "Remaining: ৳"
                        + String.format("%.2f", remaining)
                );

                remainingLabel.setForeground(
                        new Color(0, 130, 0)
                );
            }

            card.add(categoryLabel);
            card.add(Box.createVerticalStrut(5));
            card.add(amountLabel);
            card.add(progressBar);
            card.add(remainingLabel);

            budgetListPanel.add(card);
            budgetListPanel.add(
                    Box.createVerticalStrut(10)
            );
        }

        budgetListPanel.revalidate();
        budgetListPanel.repaint();
    }
}
