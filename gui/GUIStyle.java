package gui;

import java.awt.*;
import javax.swing.*;

public class GUIStyle {

    public static final Color DARK = new Color(28, 35, 51);
    public static final Color PRIMARY = new Color(65, 105, 225);
    public static final Color BACKGROUND = new Color(245, 247, 250);
    public static final Color WHITE = Color.WHITE;
    public static final Color GREEN = new Color(46, 160, 100);

    public static void styleButton(JButton button) {
        button.setBackground(PRIMARY);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setPreferredSize(new Dimension(250, 40));
    }

    public static void stylePasswordField(JPasswordField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setPreferredSize(new Dimension(250, 40));
    }

    public static void styleFrame(JFrame frame, String title) {
        frame.setTitle("UnBroke - " + title);
        frame.setSize(850, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BACKGROUND);
    }

    public static void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setForeground(DARK);
    }

}
