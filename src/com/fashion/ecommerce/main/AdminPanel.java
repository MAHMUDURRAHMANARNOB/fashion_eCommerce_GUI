package com.fashion.ecommerce.main;

import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JFrame {

    public AdminPanel(MainDashboard dashboard) {
        setTitle("Admin Panel - Fashion Store");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JTextArea info = new JTextArea();
        info.setText("Welcome Admin!\n\n" +
                     "You can:\n" +
                     "• Add new products\n" +
                     "• Manage stock\n" +
                     "• View all orders\n" +
                     "• Manage users\n\n" +
                     "(This is a demo version - features coming soon)");

        info.setEditable(false);
        info.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JButton addProductBtn = new JButton("Add New Product");

        addProductBtn.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "Product addition form will be added soon!", 
                        "Coming Soon", JOptionPane.INFORMATION_MESSAGE));

        setLayout(new BorderLayout(10, 10));
        add(title, BorderLayout.NORTH);
        add(new JScrollPane(info), BorderLayout.CENTER);
        add(addProductBtn, BorderLayout.SOUTH);
    }
}