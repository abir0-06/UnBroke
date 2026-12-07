package com.unbroke.gui;

import com.unbroke.management.UserDataManager;
import com.unbroke.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class UserDetailsFrame extends JFrame {

    private User user;
    private UserDataManager userDataManager;

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;
    private JLabel accountBalanceLabel;

    private DefaultTableModel accountModel;
    private DefaultTableModel transactionModel;

    public UserDetailsFrame(User user) {

        this.user = user;
        userDataManager = new UserDataManager();

        setTitle("UnBroke - User Details");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // User Information
        JPanel infoPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        infoPanel.setBorder(
                BorderFactory.createTitledBorder("User Information")
        );

        infoPanel.add(new JLabel("Full Name: " + user.getFullName()));
        infoPanel.add(new JLabel("User ID: " + user.getUserId()));

        infoPanel.add(new JLabel("Username: " + user.getUsername()));
        infoPanel.add(new JLabel("Role: " + user.getRole()));

        // Financial Summary
        JPanel summaryPanel = new JPanel(
                new GridLayout(1, 4, 10, 10)
        );

        summaryPanel.setBorder(
                BorderFactory.createTitledBorder("Financial Summary")
        );

        incomeLabel = new JLabel();
        expenseLabel = new JLabel();
        balanceLabel = new JLabel();
        accountBalanceLabel = new JLabel();

        summaryPanel.add(
                createCard("Total Income", incomeLabel)
        );

        summaryPanel.add(
                createCard("Total Expenses", expenseLabel)
        );

        summaryPanel.add(
                createCard("Income - Expenses", balanceLabel)
        );

        summaryPanel.add(
                createCard("Account Balance", accountBalanceLabel)
        );

        // Account Table
        String[] accountColumns = {
            "Account Name", "Account Type", "Balance", "Extra Information"
        };

        accountModel = new DefaultTableModel(
                accountColumns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable accountTable = new JTable(accountModel);
        accountTable.setRowHeight(25);

        JScrollPane accountScroll = new JScrollPane(accountTable);

        JPanel accountPanel = new JPanel(new BorderLayout());

        accountPanel.setBorder(
                BorderFactory.createTitledBorder("Accounts")
        );

        accountPanel.add(accountScroll, BorderLayout.CENTER);

        // Transaction Table
        String[] transactionColumns = {
            "ID", "Type", "Amount", "Category", "Date", "Account"
        };

        transactionModel = new DefaultTableModel(
                transactionColumns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable transactionTable = new JTable(transactionModel);
        transactionTable.setRowHeight(25);

        JScrollPane transactionScroll
                = new JScrollPane(transactionTable);

        JPanel transactionPanel = new JPanel(new BorderLayout());

        transactionPanel.setBorder(
                BorderFactory.createTitledBorder("Transaction History")
        );

        transactionPanel.add(
                transactionScroll, BorderLayout.CENTER
        );

        // Tables
        JPanel tablesPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        tablesPanel.add(accountPanel);
        tablesPanel.add(transactionPanel);

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(infoPanel, BorderLayout.NORTH);
        topPanel.add(summaryPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablesPanel, BorderLayout.CENTER);

        add(mainPanel);

        loadUserData();

        setVisible(true);
    }

    private JPanel createCard(String title, JLabel valueLabel) {

        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));

        panel.setBorder(
                BorderFactory.createTitledBorder(title)
        );

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        valueLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panel.add(valueLabel);

        return panel;
    }

    private void loadUserData() {

        ArrayList<Account> accounts
                = userDataManager.getUserAccounts(user.getUserId());

        ArrayList<Transaction> transactions
                = userDataManager.getUserTransactions(user.getUserId());

        double totalIncome = 0;
        double totalExpense = 0;
        double accountBalance = 0;

        // Load Accounts
        accountModel.setRowCount(0);

        for (Account account : accounts) {

            String extra = "";

            if (account instanceof BankAccount) {

                extra = ((BankAccount) account).getBankName();

            } else if (account instanceof Wallet) {

                extra = ((Wallet) account).getWalletType();
            }

            accountModel.addRow(new Object[]{
                account.getAccountName(),
                account.getAccountType(),
                String.format("%.2f Tk", account.getBalance()),
                extra
            });

            accountBalance += account.getBalance();
        }

        // Load Transactions
        transactionModel.setRowCount(0);

        for (Transaction transaction : transactions) {

            String accountName = "-";

            if (transaction instanceof Income) {

                totalIncome += transaction.getAmount();

            } else if (transaction instanceof Expense) {

                totalExpense += transaction.getAmount();

                accountName
                        = ((Expense) transaction).getAccountName();
            }

            transactionModel.addRow(new Object[]{
                transaction.getId(),
                transaction.getType(),
                String.format("%.2f Tk", transaction.getAmount()),
                transaction.getCategory(),
                transaction.getDate(),
                accountName
            });
        }

        // Update Summary
        incomeLabel.setText(
                String.format("%.2f Tk", totalIncome)
        );

        expenseLabel.setText(
                String.format("%.2f Tk", totalExpense)
        );

        balanceLabel.setText(
                String.format("%.2f Tk", totalIncome - totalExpense)
        );

        accountBalanceLabel.setText(
                String.format("%.2f Tk", accountBalance)
        );
    }
}
