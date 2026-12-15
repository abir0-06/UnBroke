package gui;

import javax.swing.*;
import java.awt.*;
import model.User;

public class DashboardFrame extends JFrame {

    private User user;

    public DashboardFrame(User user) {
        this.user = user;

        setTitle("Manage Budget");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(35, 180, 35, 180));
        panel.setBackground(GUIStyle.BACKGROUND);

        JLabel welcome = new JLabel(
                "Welcome, " + user.getFullName(),
                JLabel.CENTER
        );
        welcome.setFont(new Font("Arial", Font.BOLD, 24));

        JButton accountButton = new JButton("Manage Accounts");
        JButton transactionButton = new JButton("Manage Transactions");
        JButton budgetButton = new JButton("Manage Budget");
        JButton analyticsButton = new JButton("View Analytics");
        JButton logoutButton = new JButton("Logout");

        GUIStyle.styleButton(accountButton);
        GUIStyle.styleButton(transactionButton);
        GUIStyle.styleButton(budgetButton);
        GUIStyle.styleButton(analyticsButton);
        GUIStyle.styleButton(logoutButton);

        panel.add(welcome);
        panel.add(accountButton);
        panel.add(transactionButton);
        panel.add(budgetButton);
        panel.add(analyticsButton);
        panel.add(logoutButton);

        accountButton.addActionListener(e
                -> new AccountFrame(user).setVisible(true));

        transactionButton.addActionListener(e
                -> new TransactionFrame(user).setVisible(true));

        budgetButton.addActionListener(e
                -> new BudgetFrame(user).setVisible(true));

        analyticsButton.addActionListener(e
                -> new AnalyticsFrame(user).setVisible(true));

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        add(panel);
    }
}
