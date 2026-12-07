package com.unbroke.gui;

import com.unbroke.model.*;
import com.unbroke.management.*;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class DashboardFrame extends JFrame {

    private User user;

    private AccountManager accountManager;
    private TransactionManager transactionManager;

    private JLabel assetsValue;
    private JLabel incomeValue;
    private JLabel expenseValue;
    private JLabel savingsValue;

    private final DecimalFormat df
            = new DecimalFormat("#,##0.00");

    public DashboardFrame(User user) {

        this.user = user;

        accountManager
                = new AccountManager(user.getUserId());

        transactionManager
                = new TransactionManager(user.getUserId());

        setTitle("UnBroke - Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel(
                "Welcome to UnBroke, " + user.getFullName(),
                JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));

        mainPanel.add(title, BorderLayout.NORTH);

        // Financial Overview
        JPanel overviewPanel
                = new JPanel(new GridLayout(2, 2, 15, 15));

        assetsValue = new JLabel("৳0.00");
        incomeValue = new JLabel("৳0.00");
        expenseValue = new JLabel("৳0.00");
        savingsValue = new JLabel("৳0.00");

        overviewPanel.add(
                createCard("Total Assets", assetsValue)
        );

        overviewPanel.add(
                createCard("Monthly Income", incomeValue)
        );

        overviewPanel.add(
                createCard("Monthly Expense", expenseValue)
        );

        overviewPanel.add(
                createCard("Monthly Savings", savingsValue)
        );

        // Navigation Buttons
        JPanel buttonPanel
                = new JPanel(new GridLayout(4, 2, 15, 15));

        JButton transactionButton
                = new JButton("Add Income / Expense");

        JButton accountButton
                = new JButton("Manage Accounts");

        JButton budgetButton
                = new JButton("Manage Budget");

        JButton loanButton
                = new JButton("Manage Loans");

        JButton analyticsButton
                = new JButton("View Analytics");

        JButton refreshButton
                = new JButton("Refresh");

        JButton logoutButton
                = new JButton("Logout");

        buttonPanel.add(transactionButton);
        buttonPanel.add(accountButton);
        buttonPanel.add(budgetButton);
        buttonPanel.add(loanButton);
        buttonPanel.add(analyticsButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(logoutButton);

        JPanel centerPanel
                = new JPanel(new BorderLayout(15, 20));

        centerPanel.add(overviewPanel, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JLabel role = new JLabel(
                "Role: " + user.getRole(),
                JLabel.CENTER
        );

        mainPanel.add(role, BorderLayout.SOUTH);

        add(mainPanel);

        refreshOverview();

        // Navigation Actions
        transactionButton.addActionListener(e
                -> new TransactionFrame(user)
        );

        accountButton.addActionListener(e
                -> new AccountFrame(user)
        );

        budgetButton.addActionListener(e
                -> new BudgetFrame(user)
        );

        loanButton.addActionListener(e
                -> new LoanFrame(user)
        );

        analyticsButton.addActionListener(e
                -> new AnalyticsFrame(user)
        );

        // Refresh Action
        refreshButton.addActionListener(e -> {

            refreshOverview();

            JOptionPane.showMessageDialog(
                    this,
                    "Dashboard updated successfully!"
            );
        });

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }

    private JPanel createCard(
            String heading, JLabel valueLabel) {

        JPanel card = new JPanel(new BorderLayout(5, 10));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel headingLabel = new JLabel(heading);

        headingLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        card.add(headingLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void refreshOverview() {

        // Reload Accounts
        accountManager.loadAccounts();

        double totalAssets = 0;

        for (Account account : accountManager.getAccounts()) {
            totalAssets += account.getBalance();
        }

        // Current Month
        String currentMonth = YearMonth.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM")
        );

        // Reload Transactions
        transactionManager.loadTransactions();

        double monthlyIncome = 0;
        double monthlyExpense = 0;

        for (Transaction t
                : transactionManager.getTransactions()) {

            if (t.getDate().startsWith(currentMonth)) {

                if (t instanceof Income) {
                    monthlyIncome += t.getAmount();
                }

                if (t instanceof Expense) {
                    monthlyExpense += t.getAmount();
                }
            }
        }

        double monthlySavings
                = monthlyIncome - monthlyExpense;

        // Update Dashboard Values
        assetsValue.setText("৳" + df.format(totalAssets));
        incomeValue.setText("৳" + df.format(monthlyIncome));
        expenseValue.setText("৳" + df.format(monthlyExpense));
        savingsValue.setText("৳" + df.format(monthlySavings));

        if (monthlySavings < 0) {
            savingsValue.setForeground(Color.RED);
        } else {
            savingsValue.setForeground(new Color(0, 128, 0));
        }
    }
}
