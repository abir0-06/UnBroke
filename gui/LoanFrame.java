package com.unbroke.gui;

import com.unbroke.management.LoanManager;
import com.unbroke.model.Loan;

import javax.swing.*;
import java.awt.*;

public class LoanFrame extends JFrame {

    private JTextField personField;
    private JTextField amountField;
    private JTextField dueDateField;
    private JComboBox<String> typeBox;

    private LoanManager loanManager;

    public LoanFrame() {

        loanManager = new LoanManager();

        setTitle("UnBroke - Manage Loans");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        personField = new JTextField();
        amountField = new JTextField();
        dueDateField = new JTextField();

        typeBox = new JComboBox<>(new String[]{"GIVEN", "TAKEN"});

        JButton saveButton = new JButton("Save Loan");

        panel.add(new JLabel("Person Name:"));
        panel.add(personField);

        panel.add(new JLabel("Loan Amount:"));
        panel.add(amountField);

        panel.add(new JLabel("Loan Type:"));
        panel.add(typeBox);

        panel.add(new JLabel("Due Date:"));
        panel.add(dueDateField);

        panel.add(new JLabel());
        panel.add(saveButton);

        add(panel);

        saveButton.addActionListener(e -> saveLoan());

        setVisible(true);
    }

    private void saveLoan() {

        try {

            String person = personField.getText().trim();
            double amount = Double.parseDouble(amountField.getText());
            String type = (String) typeBox.getSelectedItem();
            String dueDate = dueDateField.getText().trim();

            if (person.isEmpty() || amount <= 0 || dueDate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter valid information!");
                return;
            }

            Loan loan = new Loan(person, amount, type, dueDate);

            loanManager.addLoan(loan);

            JOptionPane.showMessageDialog(this, "Loan Saved!");

            personField.setText("");
            amountField.setText("");
            dueDateField.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Amount must be a number!");
        }
    }
}
