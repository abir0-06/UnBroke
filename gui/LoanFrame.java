package com.unbroke.gui;

import com.unbroke.management.LoanManager;
import com.unbroke.model.Loan;
import com.unbroke.model.User;

import javax.swing.*;
import java.awt.*;

public class LoanFrame extends JFrame {

    private JTextField personField;
    private JTextField amountField;
    private JTextField dueDateField;

    private JComboBox<String> typeBox;

    private LoanManager loanManager;
    private User user;

    private DefaultListModel<String> loanListModel;
    private JList<String> loanList;

    public LoanFrame(User user) {

        this.user = user;

        loanManager = new LoanManager(user.getUserId());

        setTitle("UnBroke - Manage Loans");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Loan Form
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        personField = new JTextField();
        amountField = new JTextField();
        dueDateField = new JTextField();

        typeBox = new JComboBox<>(
                new String[]{"GIVEN", "TAKEN"}
        );

        JButton saveButton = new JButton("Save Loan");

        formPanel.add(new JLabel("Person Name:"));
        formPanel.add(personField);

        formPanel.add(new JLabel("Loan Amount:"));
        formPanel.add(amountField);

        formPanel.add(new JLabel("Loan Type:"));
        formPanel.add(typeBox);

        formPanel.add(new JLabel("Due Date:"));
        formPanel.add(dueDateField);

        formPanel.add(new JLabel());
        formPanel.add(saveButton);

        // Loan List
        loanListModel = new DefaultListModel<>();
        loanList = new JList<>(loanListModel);

        loanList.setFont(new Font("Arial", Font.PLAIN, 14));
        loanList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(loanList);

        JLabel listTitle = new JLabel("Saved Loan Details");
        listTitle.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        JPanel listPanel = new JPanel(new BorderLayout(5, 5));

        listPanel.add(listTitle, BorderLayout.NORTH);
        listPanel.add(scrollPane, BorderLayout.CENTER);

        // Repayment Button
        JButton repaymentButton
                = new JButton("Make Repayment");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(repaymentButton);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(listPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        saveButton.addActionListener(e -> saveLoan());

        repaymentButton.addActionListener(
                e -> makeRepayment()
        );

        refreshLoanList();

        setVisible(true);
    }

    // Save New Loan
    private void saveLoan() {

        try {

            String person = personField.getText().trim();

            double amount = Double.parseDouble(
                    amountField.getText().trim()
            );

            String type = (String) typeBox.getSelectedItem();

            String dueDate = dueDateField.getText().trim();

            if (person.isEmpty() || amount <= 0
                    || dueDate.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter valid information!"
                );

                return;
            }

            Loan loan = new Loan(
                    user.getUserId(),
                    person,
                    amount,
                    type,
                    dueDate
            );

            loanManager.addLoan(loan);

            JOptionPane.showMessageDialog(
                    this,
                    "Loan Saved!"
            );

            personField.setText("");
            amountField.setText("");
            dueDateField.setText("");

            refreshLoanList();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Amount must be a number!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    // Make Loan Repayment
    private void makeRepayment() {

        int index = loanList.getSelectedIndex();

        if (index == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a loan first!"
            );

            return;
        }

        Loan loan = loanManager.getLoans().get(index);

        if (loan.getRemainingAmount() <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "This loan is already fully paid!"
            );

            return;
        }

        String input = JOptionPane.showInputDialog(
                this,
                "Person: " + loan.getPersonName()
                + "\nRemaining Amount: ৳"
                + String.format("%.2f",
                        loan.getRemainingAmount())
                + "\n\nEnter repayment amount:"
        );

        if (input == null) {
            return;
        }

        try {

            double payment = Double.parseDouble(
                    input.trim()
            );

            loanManager.makeRepayment(index, payment);

            JOptionPane.showMessageDialog(
                    this,
                    "Repayment Successful!"
            );

            refreshLoanList();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid amount!"
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    // Refresh Loan List
    private void refreshLoanList() {

        loanManager.loadLoans();

        loanListModel.clear();

        for (Loan loan : loanManager.getLoans()) {

            String details
                    = loan.getPersonName()
                    + " | " + loan.getType()
                    + " | Total: ৳"
                    + String.format("%.2f", loan.getAmount())
                    + " | Paid: ৳"
                    + String.format("%.2f", loan.getPaidAmount())
                    + " | Remaining: ৳"
                    + String.format("%.2f",
                            loan.getRemainingAmount())
                    + " | Due: " + loan.getDueDate();

            loanListModel.addElement(details);
        }
    }
}
