package com.unbroke.gui;

import com.unbroke.management.AdminManager;
import com.unbroke.management.UserDataManager;
import com.unbroke.model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AdminDashboardFrame extends JFrame {

    private AdminManager adminManager;
    private UserDataManager userDataManager;

    private JTable userTable;
    private DefaultTableModel tableModel;

    private JLabel totalUsersLabel;
    private JLabel totalAccountsLabel;
    private JLabel totalIncomeLabel;
    private JLabel totalExpenseLabel;

    private User admin;

    public AdminDashboardFrame(User admin) {

        this.admin = admin;

        adminManager = new AdminManager();
        userDataManager = new UserDataManager();

        setTitle("UnBroke - Admin Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Header
        JLabel heading = new JLabel(
                "Welcome, " + admin.getFullName() + " (Admin)"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Summary Panel
        JPanel summaryPanel = new JPanel(
                new GridLayout(1, 4, 10, 10)
        );

        totalUsersLabel = new JLabel();
        totalAccountsLabel = new JLabel();
        totalIncomeLabel = new JLabel();
        totalExpenseLabel = new JLabel();

        summaryPanel.add(createSummaryCard(
                "Total Users", totalUsersLabel
        ));

        summaryPanel.add(createSummaryCard(
                "Total Accounts", totalAccountsLabel
        ));

        summaryPanel.add(createSummaryCard(
                "Total Income", totalIncomeLabel
        ));

        summaryPanel.add(createSummaryCard(
                "Total Expenses", totalExpenseLabel
        ));

        // User Table
        String[] columns = {
            "Full Name", "User ID", "Username", "Role"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);
        userTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(userTable);

        // Buttons
        JButton detailsButton = new JButton("View Details");
        JButton deleteButton = new JButton("Delete User");
        JButton refreshButton = new JButton("Refresh");
        JButton logoutButton = new JButton("Logout");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        buttonPanel.add(detailsButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(logoutButton);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(summaryPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Button Actions
        detailsButton.addActionListener(e -> viewUserDetails());

        deleteButton.addActionListener(e -> deleteSelectedUser());

        refreshButton.addActionListener(e -> refreshDashboard());

        logoutButton.addActionListener(e -> {

            dispose();
            new LoginFrame();

        });

        refreshDashboard();

        setVisible(true);
    }

    private JPanel createSummaryCard(
            String title, JLabel valueLabel) {

        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));

        panel.setBorder(
                BorderFactory.createTitledBorder(title)
        );

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        valueLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panel.add(valueLabel);

        return panel;
    }

    private void refreshDashboard() {

        tableModel.setRowCount(0);

        ArrayList<User> users = adminManager.getAllUsers();

        int totalAccounts = 0;
        double totalIncome = 0;
        double totalExpense = 0;

        for (User user : users) {

            tableModel.addRow(new Object[]{
                user.getFullName(),
                user.getUserId(),
                user.getUsername(),
                user.getRole()
            });

            if (user instanceof NormalUser) {

                ArrayList<Account> accounts
                        = userDataManager.getUserAccounts(
                                user.getUserId()
                        );

                ArrayList<Transaction> transactions
                        = userDataManager.getUserTransactions(
                                user.getUserId()
                        );

                totalAccounts += accounts.size();

                for (Transaction transaction : transactions) {

                    if (transaction instanceof Income) {
                        totalIncome += transaction.getAmount();
                    }

                    if (transaction instanceof Expense) {
                        totalExpense += transaction.getAmount();
                    }
                }
            }
        }

        totalUsersLabel.setText(
                String.valueOf(adminManager.getTotalUsers())
        );

        totalAccountsLabel.setText(
                String.valueOf(totalAccounts)
        );

        totalIncomeLabel.setText(
                String.format("%.2f Tk", totalIncome)
        );

        totalExpenseLabel.setText(
                String.format("%.2f Tk", totalExpense)
        );
    }

    private void viewUserDetails() {

        int selectedRow = userTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first!"
            );

            return;
        }

        String userId = tableModel.getValueAt(
                selectedRow, 1
        ).toString();

        User selectedUser = null;

        for (User user : adminManager.getAllUsers()) {

            if (user.getUserId().equals(userId)) {
                selectedUser = user;
                break;
            }
        }

        if (selectedUser != null) {

            new UserDetailsFrame(selectedUser);
        }
    }

    private void deleteSelectedUser() {

        int selectedRow = userTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first!"
            );

            return;
        }

        String userId = tableModel.getValueAt(
                selectedRow, 1
        ).toString();

        String username = tableModel.getValueAt(
                selectedRow, 2
        ).toString();

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete user: "
                + username + "?\nAll financial data will also be deleted.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = adminManager.deleteUser(userId);

                if (deleted) {

                    JOptionPane.showMessageDialog(
                            this,
                            "User deleted successfully!"
                    );

                    refreshDashboard();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "User not found!"
                    );
                }

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage()
                );
            }
        }
    }
}
