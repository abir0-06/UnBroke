package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import model.*;
import management.BudgetManager;

public class BudgetFrame extends JFrame {

    private BudgetManager manager;

    private JComboBox<String> categoryBox;
    private JTextField limitField;
    private JTextArea displayArea;

    public BudgetFrame(User user) {

        manager = new BudgetManager(user.getUserId());

        GUIStyle.styleFrame(this, "Manage Budget");

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        categoryBox = new JComboBox<>(new String[]{
            "Food", "Transport", "Rent", "Bills",
            "Shopping", "Education", "Health",
            "Entertainment", "Other"
        });

        limitField = new JTextField();
        displayArea = new JTextArea(12, 35);
        displayArea.setEditable(false);

        JButton setButton = new JButton("Set Budget");
        JButton deleteButton = new JButton("Delete Budget");
        JButton refreshButton = new JButton("Refresh");

        panel.add(new JLabel("Category:"));
        panel.add(categoryBox);

        panel.add(new JLabel("Monthly Limit:"));
        panel.add(limitField);

        panel.add(setButton);
        panel.add(deleteButton);

        panel.add(refreshButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        setButton.addActionListener(e -> setBudget());
        deleteButton.addActionListener(e -> deleteBudget());
        refreshButton.addActionListener(e -> refreshBudgets());

        refreshBudgets();
    }

    private void setBudget() {

        try {
            String category = (String) categoryBox.getSelectedItem();
            double limit = Double.parseDouble(limitField.getText());

            manager.setBudget(category, limit);

            JOptionPane.showMessageDialog(
                    this, "Budget saved successfully!"
            );

            limitField.setText("");
            refreshBudgets();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteBudget() {

        try {
            String category = (String) categoryBox.getSelectedItem();

            manager.deleteBudget(category);

            JOptionPane.showMessageDialog(
                    this, "Budget deleted!"
            );

            refreshBudgets();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshBudgets() {

        displayArea.setText("");

        ArrayList<Budget> budgets = manager.getBudgets();

        for (int i = 0; i < budgets.size(); i++) {

            Budget b = budgets.get(i);

            displayArea.append(
                    b.getCategory()
                    + " | Monthly Limit: "
                    + b.getMonthlyLimit()
                    + "\n"
            );
        }
    }
}
