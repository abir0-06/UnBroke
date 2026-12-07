package com.unbroke.gui;

import com.unbroke.management.UserManager;
import com.unbroke.model.NormalUser;

import javax.swing.*;
import java.awt.*;

public class RegistrationFrame extends JFrame {

    private JTextField nameField;
    private JTextField userIdField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private UserManager userManager;

    public RegistrationFrame() {

        userManager = new UserManager();

        setTitle("UnBroke - Registration");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        nameField = new JTextField();
        userIdField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton registerButton = new JButton("Register");

        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);

        panel.add(new JLabel("User ID:"));
        panel.add(userIdField);

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(new JLabel());
        panel.add(registerButton);

        add(panel);

        registerButton.addActionListener(e -> registerUser());

        setVisible(true);
    }

    private void registerUser() {

        String fullName = nameField.getText().trim();
        String userId = userIdField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (fullName.isEmpty() || userId.isEmpty()
                || username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        if (!userId.matches("\\d+")) {

            JOptionPane.showMessageDialog(this,
                    "User ID must contain numbers only!");
            return;
        }

        NormalUser user = new NormalUser(
                fullName, userId, username, password
        );

        boolean added = userManager.addUser(user);

        if (added) {

            JOptionPane.showMessageDialog(this,
                    "Registration Successful!");

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Username or User ID already exists!");
        }
    }
}
