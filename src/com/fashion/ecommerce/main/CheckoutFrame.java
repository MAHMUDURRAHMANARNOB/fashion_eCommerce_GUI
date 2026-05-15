package com.fashion.ecommerce.main;

import com.fashion.ecommerce.models.Product;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CheckoutFrame extends JFrame {

    public CheckoutFrame(List<Product> cart, MainDashboard dashboard) {
        setTitle("Checkout");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(0, 1, 10, 15));

        double total = 0;
        for (Product p : cart) {
            total += p.getPrice();
        }

        JPanel summaryPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        summaryPanel.add(new JLabel("Total Items:"));
        summaryPanel.add(new JLabel(String.valueOf(cart.size())));

        summaryPanel.add(new JLabel("Total Amount:"));
        summaryPanel.add(new JLabel("$" + String.format("%.2f", total)));

        add(new JLabel("Order Summary", SwingConstants.CENTER));
        add(summaryPanel);

        add(new JLabel("Shipping Address:"));
        JTextField addressField = new JTextField("123 George Street, Sydney NSW 2000");
        add(addressField);

        JButton confirmBtn = new JButton("Confirm & Place Order");
        confirmBtn.setFont(new Font("Arial", Font.BOLD, 16));
        add(confirmBtn);

        confirmBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "✅ Order Placed Successfully!\nThank you for shopping with us.", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
            cart.clear();           // Empty the cart
            dispose();
            dashboard.dispose();    // Close dashboard
            new LoginFrame().setVisible(true);  // Back to login
        });
    }
}