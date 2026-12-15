package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import model.User;
import management.UserManager;

public class AdminDashboardFrame extends JFrame {

    private User user;
    private UserManager userManager;

    public AdminDashboardFrame(User user) {
        this.user = user;
        userManager = new UserManager();

        setTitle("Manage Budget");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "Admin Dashboard",
                JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 25));

        String[] columns = {
            "Full Name", "User ID", "Username", "Role"
        };

        String[][] rows = getUserData();

        JTable table = new JTable(rows, columns);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton refreshButton = new JButton("Refresh");
        JButton logoutButton = new JButton("Logout");

        GUIStyle.styleButton(refreshButton);
        GUIStyle.styleButton(logoutButton);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        bottomPanel.add(logoutButton);

        refreshButton.addActionListener(e -> {
            table.setModel(new javax.swing.table.DefaultTableModel(
                    getUserData(), columns
            ));
        });

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private String[][] getUserData() {

        ArrayList<User> users = userManager.getAllUsers();

        String[][] data = new String[users.size()][4];

        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);

            data[i][0] = u.getFullName();
            data[i][1] = u.getUserId();
            data[i][2] = u.getUsername();
            data[i][3] = u.getRole();
        }

        return data;
    }
}
