package com.fashion.ecommerce.main;

import com.fashion.ecommerce.models.Product;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CartFrame extends JFrame {

    public CartFrame(List<Product> cart, final MainDashboard dashboard) {
        setTitle("Shopping Cart");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultListModel<Product> model = new DefaultListModel<>();
        for (Product p : cart) {
            model.addElement(p);
        }

        JList<Product> cartList = new JList<>(model);
        JScrollPane scroll = new JScrollPane(cartList);
        scroll.setBorder(BorderFactory.createTitledBorder("Items in Cart"));

        add(scroll, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        JButton checkoutBtn = new JButton("Proceed to Checkout");
        checkoutBtn.setFont(new Font("Arial", Font.BOLD, 14));
        
        bottomPanel.add(checkoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        checkoutBtn.addActionListener(e -> {
            if (!cart.isEmpty()) {
                dispose();
                new CheckoutFrame(cart, dashboard).setVisible(true);
            }
        });
    }
}