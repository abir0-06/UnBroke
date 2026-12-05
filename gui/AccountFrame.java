package com.unbroke.gui;

import com.unbroke.management.AccountManager;
import com.unbroke.model.*;

import javax.swing.*;
import java.awt.*;

public class AccountFrame extends JFrame {

    private JTextField nameField;
    private JTextField balanceField;
    private JTextField extraField;
    private JComboBox<String> typeBox;

    private AccountManager accountManager;

    public AccountFrame() {

        accountManager = new AccountManager();

        setTitle("UnBroke - Manage Accounts");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        JLabel typeLabel = new JLabel("Account Type:");
        typeBox = new JComboBox<>(new String[]{"BANK", "WALLET"});

        JLabel nameLabel = new JLabel("Account Name:");
        nameField = new JTextField();

        JLabel balanceLabel = new JLabel("Initial Balance:");
        balanceField = new JTextField();

        JLabel extraLabel = new JLabel("Bank / Wallet Name:");
        extraField = new JTextField();

        JButton saveButton = new JButton("Save Account");

        panel.add(typeLabel);
        panel.add(typeBox);

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(balanceLabel);
        panel.add(balanceField);

        panel.add(extraLabel);
        panel.add(extraField);

        panel.add(new JLabel());
        panel.add(saveButton);

        add(panel);

        saveButton.addActionListener(e -> saveAccount());

        setVisible(true);
    }

    private void saveAccount() {

        try {

            String name = nameField.getText().trim();

            double balance = Double.parseDouble(balanceField.getText());

            String extra = extraField.getText().trim();

            String type = (String) typeBox.getSelectedItem();

            if (name.isEmpty() || extra.isEmpty() || balance < 0) {
                JOptionPane.showMessageDialog(this, "Enter valid information!");
                return;
            }

            Account account;

            if (type.equals("BANK")) {
                account = new BankAccount(name, balance, extra);
            } else {
                account = new Wallet(name, balance, extra);
            }

            accountManager.addAccount(account);

            JOptionPane.showMessageDialog(this, "Account Saved!");

            nameField.setText("");
            balanceField.setText("");
            extraField.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Balance must be a number!");
        }
    }
}
