package gui;

import management.LoginManager;
import model.User;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private LoginManager loginManager;

    public LoginFrame() {

        loginManager = new LoginManager();

        setTitle("UnBroke - Login");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(GUIStyle.BACKGROUND);
        mainPanel.setLayout(new GridBagLayout());

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(350, 340));
        panel.setBackground(GUIStyle.WHITE);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Welcome to UnBroke");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(GUIStyle.DARK);
        title.setHorizontalAlignment(JLabel.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(title, gbc);

        JLabel usernameLabel = new JLabel("Username");
        GUIStyle.styleLabel(usernameLabel);

        gbc.gridy = 1;
        panel.add(usernameLabel, gbc);

        usernameField = new JTextField();
        GUIStyle.styleField(usernameField);

        gbc.gridy = 2;
        panel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password");
        GUIStyle.styleLabel(passwordLabel);

        gbc.gridy = 3;
        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        GUIStyle.stylePasswordField(passwordField);

        gbc.gridy = 4;
        panel.add(passwordField, gbc);

        JButton loginButton = new JButton("LOGIN");
        GUIStyle.styleButton(loginButton);

        gbc.gridy = 5;
        panel.add(loginButton, gbc);

        JButton registerButton = new JButton("Create New Account");
        registerButton.setFont(new Font("Arial", Font.PLAIN, 13));
        registerButton.setForeground(GUIStyle.PRIMARY);
        registerButton.setContentAreaFilled(false);
        registerButton.setBorderPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy = 6;
        panel.add(registerButton, gbc);

        loginButton.addActionListener(e -> login());

        registerButton.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
        });

        mainPanel.add(panel);
        add(mainPanel);
    }

    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password."
            );
            return;
        }

        User user = loginManager.login(username, password);

        if (user == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Welcome, " + user.getFullName() + "!"
        );

        dispose();

        if (user.getRole().equals("ADMIN")) {
            new AdminDashboardFrame(user).setVisible(true);
        } else {
            new DashboardFrame(user).setVisible(true);
        }
    }

}
