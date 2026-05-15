package com.fashion.ecommerce.main;

import com.fashion.ecommerce.models.User;
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    // Fake Database
    private static final Map<String, User> users = new HashMap<>();

    static {
        users.put("customer", new User("customer", "123", "customer@gmail.com", false));
        users.put("admin", new User("admin", "admin123", "admin@gmail.com", true));
    }

    public LoginFrame() {
        setTitle("Fashion Store - Login");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);

        JLabel titleLabel = new JLabel("Fashion E-Store");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(18);
        add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(18);
        add(passwordField, gbc);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(loginButton, gbc);

        gbc.gridx = 1;
        add(registerButton, gbc);

        // Action Listeners
        loginButton.addActionListener(e -> performLogin());
        registerButton.addActionListener(e -> new RegisterFrame(this).setVisible(true));
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        User user = users.get(username);

        if (user != null && user.getPassword().equals(password)) {
            dispose(); // Close login window
            new MainDashboard(user).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!", 
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Getter for RegisterFrame to add new users
    public static Map<String, User> getUsersDatabase() {
        return users;
    }
}