package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import model.*;
import management.AccountManager;
import exception.InsufficientBalanceException;

public class AccountFrame extends JFrame {

    private User user;
    private AccountManager manager;

    private JTextField nameField;
    private JTextField balanceField;
    private JTextField extraField;
    private JTextField amountField;

    private JComboBox<String> typeBox;
    private JComboBox<String> accountBox;

    private JTextArea displayArea;

    public AccountFrame(User user) {
        this.user = user;
        manager = new AccountManager(user.getUserId());

        GUIStyle.styleFrame(this, "Manage Accounts");

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        nameField = new JTextField();
        balanceField = new JTextField();
        extraField = new JTextField();
        amountField = new JTextField();

        typeBox = new JComboBox<>(new String[]{"BANK", "WALLET"});
        accountBox = new JComboBox<>();

        JButton addButton = new JButton("Add Account");
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton deleteButton = new JButton("Delete Account");
        JButton refreshButton = new JButton("Refresh");

        displayArea = new JTextArea(10, 35);
        displayArea.setEditable(false);

        panel.add(new JLabel("Account Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Account Type:"));
        panel.add(typeBox);

        panel.add(new JLabel("Opening Balance:"));
        panel.add(balanceField);

        panel.add(new JLabel("Extra Information:"));
        panel.add(extraField);

        panel.add(new JLabel("Select Account:"));
        panel.add(accountBox);

        panel.add(new JLabel("Amount:"));
        panel.add(amountField);

        panel.add(addButton);
        panel.add(depositButton);

        panel.add(withdrawButton);
        panel.add(deleteButton);

        panel.add(refreshButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> addAccount());
        depositButton.addActionListener(e -> deposit());
        withdrawButton.addActionListener(e -> withdraw());
        deleteButton.addActionListener(e -> deleteAccount());
        refreshButton.addActionListener(e -> refreshAccounts());

        refreshAccounts();
    }

    private void addAccount() {
        try {
            String name = nameField.getText().trim();
            String type = (String) typeBox.getSelectedItem();
            double balance = Double.parseDouble(balanceField.getText());
            String extra = extraField.getText().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException("Enter account name.");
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

            manager.addAccount(account);

            JOptionPane.showMessageDialog(this, "Account added!");
            refreshAccounts();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deposit() {
        try {
            String name = (String) accountBox.getSelectedItem();
            double amount = Double.parseDouble(amountField.getText());

            manager.deposit(name, amount);

            JOptionPane.showMessageDialog(this, "Deposit successful!");
            refreshAccounts();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void withdraw() {
        try {
            String name = (String) accountBox.getSelectedItem();
            double amount = Double.parseDouble(amountField.getText());

            manager.withdraw(name, amount);

            JOptionPane.showMessageDialog(this, "Withdrawal successful!");
            refreshAccounts();

        } catch (InsufficientBalanceException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteAccount() {
        try {
            String name = (String) accountBox.getSelectedItem();

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Delete this account?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                boolean deleted = manager.deleteAccount(name);

                if (deleted) {
                    JOptionPane.showMessageDialog(this, "Account deleted!");
                }

                refreshAccounts();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshAccounts() {

        manager.loadAccounts();

        accountBox.removeAllItems();
        displayArea.setText("");

        ArrayList<Account> accounts = manager.getAccounts();

        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);

            accountBox.addItem(a.getAccountName());

            displayArea.append(
                    "Name: " + a.getAccountName()
                    + " | Type: " + a.getAccounttype()
                    + " | Balance: " + a.getBalance()
                    + "\n"
            );
        }
    }
}
