package com.unbroke.gui;

import com.unbroke.model.User;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private User user;

    public DashboardFrame(User user) {

        this.user = user;

        setTitle("UnBroke - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "Welcome to UnBroke, " + user.getUsername(),
                JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 15, 15));

        JButton transactionButton = new JButton("Add Income / Expense");
        JButton accountButton = new JButton("Manage Accounts");
        JButton budgetButton = new JButton("Manage Budget");
        JButton loanButton = new JButton("Manage Loans");
        JButton savingsButton = new JButton("Savings Goals");
        JButton analyticsButton = new JButton("View Analytics");
        JButton logoutButton = new JButton("Logout");

        buttonPanel.add(transactionButton);
        buttonPanel.add(accountButton);
        buttonPanel.add(budgetButton);
        buttonPanel.add(loanButton);
        buttonPanel.add(savingsButton);
        buttonPanel.add(analyticsButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        JLabel role = new JLabel("Role: " + user.getRole(), JLabel.CENTER);

        mainPanel.add(role, BorderLayout.SOUTH);

        add(mainPanel);

        transactionButton.addActionListener(e -> {
            new TransactionFrame();
        });

        accountButton.addActionListener(e -> {
            new AccountFrame();
        });

        budgetButton.addActionListener(e -> {
            new BudgetFrame();
        });

        loanButton.addActionListener(e -> {
            new LoanFrame();
        });

        savingsButton.addActionListener(e -> {
            new SavingsFrame();
        });

        analyticsButton.addActionListener(e -> {
            new AnalyticsFrame();
        });

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}
