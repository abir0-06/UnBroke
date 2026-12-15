package gui;

import javax.swing.*;
import java.awt.*;

import management.UserManager;
import model.NormalUser;

public class RegisterFrame extends JFrame {

    private JTextField fullNameField;
    private JTextField userIdField;
    private JTextField usernameField;

    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private UserManager userManager;

    public RegisterFrame() {

        userManager = new UserManager();

        setTitle("UnBroke - Register");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 20, 8, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Create Your Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setForeground(new Color(35, 45, 60));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;

        // Full Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(new JLabel("Full Name:"), gbc);

        fullNameField = new JTextField(18);
        gbc.gridx = 1;
        mainPanel.add(fullNameField, gbc);

        // User ID
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(new JLabel("User ID:"), gbc);

        userIdField = new JTextField(18);
        gbc.gridx = 1;
        mainPanel.add(userIdField, gbc);

        // Username
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(18);
        gbc.gridx = 1;
        mainPanel.add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 4;
        mainPanel.add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(18);
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);

        // Confirm Password
        gbc.gridx = 0;
        gbc.gridy = 5;
        mainPanel.add(new JLabel("Confirm Password:"), gbc);

        confirmPasswordField = new JPasswordField(18);
        gbc.gridx = 1;
        mainPanel.add(confirmPasswordField, gbc);

        // Register Button
        JButton registerButton = new JButton("Register");
        registerButton.setBackground(new Color(35, 150, 110));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        mainPanel.add(registerButton, gbc);

        // Back Button
        JButton backButton = new JButton("Back to Login");
        gbc.gridy = 7;
        mainPanel.add(backButton, gbc);

        registerButton.addActionListener(e -> registerUser());

        backButton.addActionListener(e -> dispose());

        add(mainPanel);
    }

    private void registerUser() {

        String fullName = fullNameField.getText().trim();
        String userId = userIdField.getText().trim();
        String username = usernameField.getText().trim();

        String password = new String(passwordField.getPassword());
        String confirmPassword
                = new String(confirmPasswordField.getPassword());

        // Check empty fields
        if (fullName.isEmpty() || userId.isEmpty()
                || username.isEmpty() || password.isEmpty()
                || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );

            return;
        }

        // Check password matching
        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match."
            );

            return;
        }

        // Create a new NormalUser
        NormalUser user = new NormalUser(
                fullName,
                userId,
                username,
                password
        );

        // Save user
        boolean registered = userManager.registerUser(user);

        if (registered) {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration successful!"
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "User ID or Username already exists."
            );
        }
    }
}
