package com.unbroke.gui;

import com.unbroke.management.UserManager;
import com.unbroke.model.NormalUser;

import javax.swing.*;
import java.awt.*;

public class RegistrationFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private UserManager userManager;

    public RegistrationFrame() {

        userManager = new UserManager();

        setTitle("UnBroke - Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JButton registerButton = new JButton("Register");

        panel.add(usernameLabel);
        panel.add(usernameField);

        panel.add(passwordLabel);
        panel.add(passwordField);

        panel.add(new JLabel());
        panel.add(registerButton);

        add(panel);

        registerButton.addActionListener(e -> registerUser());

        setVisible(true);
    }

    private void registerUser() {

        String username = usernameField.getText().trim();

        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        NormalUser user = new NormalUser(username, password);

        boolean added = userManager.addUser(user);

        if (added) {

            JOptionPane.showMessageDialog(this, "Registration Successful!");

            dispose();

        } else {

            JOptionPane.showMessageDialog(this, "Username already exists!");
        }
    }
}
