package com.unbroke.gui;

import com.unbroke.management.SavingsManager;
import com.unbroke.model.SavingsGoal;

import javax.swing.*;
import java.awt.*;

public class SavingsFrame extends JFrame {

    private JTextField goalField;
    private JTextField targetField;
    private JTextField savingField;

    private SavingsManager savingsManager;

    public SavingsFrame() {

        savingsManager = new SavingsManager();

        setTitle("UnBroke - Savings Goals");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        goalField = new JTextField();
        targetField = new JTextField();
        savingField = new JTextField();

        JButton createButton = new JButton("Create Goal");
        JButton addButton = new JButton("Add Savings");

        panel.add(new JLabel("Goal Name:"));
        panel.add(goalField);

        panel.add(new JLabel("Target Amount:"));
        panel.add(targetField);

        panel.add(new JLabel("Add Savings Amount:"));
        panel.add(savingField);

        panel.add(createButton);
        panel.add(addButton);

        add(panel);

        createButton.addActionListener(e -> createGoal());
        addButton.addActionListener(e -> addSavings());

        setVisible(true);
    }

    private void createGoal() {

        try {

            String name = goalField.getText().trim();
            double target = Double.parseDouble(targetField.getText());

            if (name.isEmpty() || target <= 0) {
                JOptionPane.showMessageDialog(this, "Enter valid information!");
                return;
            }

            SavingsGoal goal = new SavingsGoal(name, target);

            savingsManager.addGoal(goal);

            JOptionPane.showMessageDialog(this, "Savings Goal Created!");

            goalField.setText("");
            targetField.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Target must be a number!");
        }
    }

    private void addSavings() {

        try {

            int index = Integer.parseInt(
                    JOptionPane.showInputDialog(this, "Enter Goal Index (starting from 0):")
            );

            double amount = Double.parseDouble(savingField.getText());

            savingsManager.addSavings(index, amount);

            JOptionPane.showMessageDialog(this, "Savings Added!");

            savingField.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Invalid input or savings goal!");
        }
    }
}
