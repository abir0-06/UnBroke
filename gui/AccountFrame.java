package com.unbroke.gui;

import com.unbroke.management.AccountManager;
import com.unbroke.model.*;
import com.unbroke.utility.DateManager;

import javax.swing.*;
import java.awt.*;

public class AccountFrame extends JFrame {

    private JTextField nameField;
    private JTextField balanceField;
    private JTextField extraField;

    private JComboBox<String> typeBox;

    private AccountManager accountManager;
    private User user;

    private DefaultListModel<String> accountListModel;
    private JList<String> accountList;

    public AccountFrame(User user) {

        this.user = user;
        accountManager = new AccountManager(user.getUserId());

        setTitle("UnBroke - Manage Accounts");
        setSize(550, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        typeBox = new JComboBox<>(new String[]{"BANK", "WALLET"});

        nameField = new JTextField();
        balanceField = new JTextField();
        extraField = new JTextField();

        JButton saveButton = new JButton("Save Account");
        JButton deleteButton = new JButton("Delete Selected Account");
        JButton transferButton = new JButton("Transfer Money");

        formPanel.add(new JLabel("Account Type:"));
        formPanel.add(typeBox);

        formPanel.add(new JLabel("Account Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Initial Balance:"));
        formPanel.add(balanceField);

        formPanel.add(new JLabel("Bank / Wallet Name:"));
        formPanel.add(extraField);

        formPanel.add(saveButton);
        formPanel.add(deleteButton);

        JPanel listPanel = new JPanel(new BorderLayout(5, 5));

        JLabel titleLabel = new JLabel("Saved Accounts");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        accountListModel = new DefaultListModel<>();
        accountList = new JList<>(accountListModel);

        accountList.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(accountList);

        listPanel.add(titleLabel, BorderLayout.NORTH);
        listPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(transferButton);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(listPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        saveButton.addActionListener(e -> saveAccount());
        deleteButton.addActionListener(e -> deleteAccount());
        transferButton.addActionListener(e -> transferMoney());

        refreshAccountList();

        setVisible(true);
    }

    private void saveAccount() {

        try {

            String name = nameField.getText().trim();
            String balanceText = balanceField.getText().trim();
            String extra = extraField.getText().trim();

            String type = (String) typeBox.getSelectedItem();

            if (name.isEmpty() || balanceText.isEmpty() || extra.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Fill in all fields!"
                );
                return;
            }

            double balance = Double.parseDouble(balanceText);

            if (balance < 0) {
                JOptionPane.showMessageDialog(
                        this, "Balance cannot be negative!"
                );
                return;
            }

            if (accountManager.findAccount(name) != null) {
                JOptionPane.showMessageDialog(
                        this, "Account already exists!"
                );
                return;
            }

            Account account;

            if (type.equals("BANK")) {
                account = new BankAccount(
                        user.getUserId(), name, balance, extra
                );
            } else {
                account = new Wallet(
                        user.getUserId(), name, balance, extra
                );
            }

            accountManager.addAccount(account);

            JOptionPane.showMessageDialog(this, "Account Saved!");

            nameField.setText("");
            balanceField.setText("");
            extraField.setText("");

            refreshAccountList();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Balance must be a number!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }

    private void deleteAccount() {

        String selected = accountList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(
                    this, "Please select an account!"
            );
            return;
        }

        String accountName = selected.split("\\|")[0].trim();

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + accountName + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = accountManager.deleteAccount(accountName);

                if (deleted) {
                    JOptionPane.showMessageDialog(
                            this, "Account deleted successfully!"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            this, "Account not found!"
                    );
                }

                refreshAccountList();

            } catch (IllegalArgumentException e) {

                JOptionPane.showMessageDialog(
                        this, e.getMessage()
                );
            }
        }
    }

    private void transferMoney() {

        try {

            accountManager.loadAccounts();

            if (accountManager.getAccounts().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please create an account first!"
                );
                return;
            }

            String[] sources = new String[accountManager.getAccounts().size() + 1];

            sources[0] = "Income Balance";

            for (int i = 0; i < accountManager.getAccounts().size(); i++) {
                sources[i + 1]
                        = accountManager.getAccounts().get(i).getAccountName();
            }

            String from = (String) JOptionPane.showInputDialog(
                    this,
                    "Select transfer source:",
                    "Transfer Money",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    sources,
                    sources[0]
            );

            if (from == null) {
                return;
            }

            String[] destinations = new String[accountManager.getAccounts().size()];

            int count = 0;

            for (Account account : accountManager.getAccounts()) {

                if (!account.getAccountName().equalsIgnoreCase(from)) {
                    destinations[count++] = account.getAccountName();
                }
            }

            if (count == 0) {
                JOptionPane.showMessageDialog(
                        this, "No destination account available!"
                );
                return;
            }

            String[] availableDestinations
                    = new String[count];

            System.arraycopy(
                    destinations, 0,
                    availableDestinations, 0, count
            );

            String to = (String) JOptionPane.showInputDialog(
                    this,
                    "Select destination account:",
                    "Transfer Money",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    availableDestinations,
                    availableDestinations[0]
            );

            if (to == null) {
                return;
            }

            String amountText = JOptionPane.showInputDialog(
                    this, "Enter transfer amount:"
            );

            if (amountText == null) {
                return;
            }

            double amount = Double.parseDouble(amountText.trim());

            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Amount must be greater than zero!"
                );
            }

            String date = DateManager.getCurrentDate();

            if (from.equals("Income Balance")) {

                accountManager.transferFromIncome(
                        to, amount, date
                );

            } else {

                accountManager.transfer(
                        from, to, amount, date
                );
            }

            JOptionPane.showMessageDialog(
                    this, "Money transferred successfully!"
            );

            refreshAccountList();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid amount!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this, e.getMessage()
            );
        }
    }

    private void refreshAccountList() {

        accountManager.loadAccounts();
        accountListModel.clear();

        for (Account account : accountManager.getAccounts()) {

            String details = account.getAccountName()
                    + " | " + account.getAccountType()
                    + " | Balance: ৳"
                    + String.format("%.2f", account.getBalance());

            accountListModel.addElement(details);
        }
    }
}
