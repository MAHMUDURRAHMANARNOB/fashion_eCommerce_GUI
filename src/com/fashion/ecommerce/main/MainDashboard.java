// package com.fashion.ecommerce.main;

// import com.fashion.ecommerce.models.Product;
// import com.fashion.ecommerce.models.User;
// import javax.swing.*;
// import java.awt.*;
// import java.util.ArrayList;
// import java.util.List;

// public class MainDashboard extends JFrame {

//     private User currentUser;
//     private List<Product> allProducts = new ArrayList<>();
//     private List<Product> cart = new ArrayList<>();
    
//     private DefaultListModel<Product> listModel;
//     private JList<Product> productList;

//     public MainDashboard(User user) {
//         this.currentUser = user;
//         setTitle("Fashion Store - Welcome, " + user.getUsername());
//         setSize(950, 650);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         loadSampleProducts();

//         // ====================== MENU BAR ======================
//         JMenuBar menuBar = new JMenuBar();
//         JMenu menu = new JMenu("Options");
        
//         JMenuItem cartItem = new JMenuItem("🛒 View Cart");
//         JMenuItem adminItem = new JMenuItem("⚙️ Admin Panel");
//         JMenuItem logoutItem = new JMenuItem("Logout");

//         cartItem.addActionListener(e -> showCart());
//         logoutItem.addActionListener(e -> logout());
//         adminItem.addActionListener(e -> showAdminPanel());
//         adminItem.setEnabled(user.isAdmin());

//         menu.add(cartItem);
//         menu.add(adminItem);
//         menu.addSeparator();
//         menu.add(logoutItem);
//         menuBar.add(menu);
//         setJMenuBar(menuBar);

//         // ====================== LAYOUT ======================
//         setLayout(new BorderLayout(10, 10));

//         // Top Panel - Search & Filter
//         JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
//         JTextField searchField = new JTextField(20);
//         JButton searchBtn = new JButton("Search");
//         String[] categories = {"All", "Shirt", "Pants", "Dress", "Jacket"};
//         final JComboBox<String> categoryBox = new JComboBox<>(categories);

//         topPanel.add(new JLabel("Search Product:"));
//         topPanel.add(searchField);
//         topPanel.add(searchBtn);
//         topPanel.add(new JLabel("   Category:"));
//         topPanel.add(categoryBox);

//         add(topPanel, BorderLayout.NORTH);

//         // Product List
//         listModel = new DefaultListModel<>();
//         updateProductList(allProducts);

//         productList = new JList<>(listModel);
//         productList.setCellRenderer(new ProductRenderer());
//         productList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

//         JScrollPane scrollPane = new JScrollPane(productList);
//         scrollPane.setBorder(BorderFactory.createTitledBorder("Available Products"));
//         add(scrollPane, BorderLayout.CENTER);

//         // Bottom Panel
//         JPanel bottomPanel = new JPanel();
//         JButton addToCartBtn = new JButton("🛒 Add to Cart");
//         addToCartBtn.setFont(new Font("Arial", Font.BOLD, 14));
//         bottomPanel.add(addToCartBtn);
//         add(bottomPanel, BorderLayout.SOUTH);

//         // ====================== ACTIONS ======================
//         addToCartBtn.addActionListener(e -> addToCart());

//         searchBtn.addActionListener(e -> {
//             String query = searchField.getText().toLowerCase().trim();
//             String selectedCategory = (String) categoryBox.getSelectedItem();

//             List<Product> filtered = new ArrayList<>();
            
//             for (Product p : allProducts) {
//                 boolean matchName = p.getName().toLowerCase().contains(query);
//                 boolean matchCategory = selectedCategory.equals("All") || 
//                                        p.getCategory().equals(selectedCategory);
                
//                 if (matchName && matchCategory) {
//                     filtered.add(p);
//                 }
//             }
//             updateProductList(filtered);
//         });
//     }

//     private void loadSampleProducts() {
//         allProducts.add(new Product(1, "Slim Fit Oxford Shirt", "Shirt", 49.99, "M", "", 45));
//         allProducts.add(new Product(2, "Classic Denim Jeans", "Pants", 79.99, "32", "", 30));
//         allProducts.add(new Product(3, "Floral Summer Dress", "Dress", 59.99, "S", "", 20));
//         allProducts.add(new Product(4, "Black Leather Jacket", "Jacket", 149.99, "L", "", 12));
//         allProducts.add(new Product(5, "Chino Casual Pants", "Pants", 54.99, "30", "", 35));
//         allProducts.add(new Product(6, "White Formal Shirt", "Shirt", 39.99, "L", "", 50));
//     }

//     private void updateProductList(List<Product> products) {
//         listModel.clear();
//         for (Product p : products) {
//             listModel.addElement(p);
//         }
//     }

//     private void addToCart() {
//         Product selected = productList.getSelectedValue();
//         if (selected == null) {
//             JOptionPane.showMessageDialog(this, "Please select a product!", "Warning", JOptionPane.WARNING_MESSAGE);
//             return;
//         }
//         if (selected.getStock() <= 0) {
//             JOptionPane.showMessageDialog(this, "Sorry, this product is out of stock!", "Out of Stock", JOptionPane.ERROR_MESSAGE);
//             return;
//         }
        
//         cart.add(selected);
//         JOptionPane.showMessageDialog(this, selected.getName() + " added to cart!", 
//                     "Success", JOptionPane.INFORMATION_MESSAGE);
//     }

//     private void showCart() {
//         if (cart.isEmpty()) {
//             JOptionPane.showMessageDialog(this, "Your cart is empty!", "Cart", JOptionPane.INFORMATION_MESSAGE);
//             return;
//         }
//         new CartFrame(cart, this).setVisible(true);
//     }

//     private void showAdminPanel() {
//         if (currentUser.isAdmin()) {
//             new AdminPanel(this).setVisible(true);
//         }
//     }

//     private void logout() {
//         int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", 
//                         "Logout", JOptionPane.YES_NO_OPTION);
//         if (confirm == JOptionPane.YES_OPTION) {
//             dispose();
//             new LoginFrame().setVisible(true);
//         }
//     }

//     // Getter for CartFrame
//     public List<Product> getCart() {
//         return cart;
//     }
// }

package com.fashion.ecommerce.main;

import com.fashion.ecommerce.models.Product;
import com.fashion.ecommerce.models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainDashboard extends JFrame {

    private User currentUser;
    private List<Product> allProducts = new ArrayList<>();
    private List<Product> cart = new ArrayList<>();

    private JTable productTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> categoryBox;

    public MainDashboard(User user) {
        this.currentUser = user;
        setTitle("Fashion Store - Welcome, " + user.getUsername());
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadSampleProducts();

        // ==================== MENU BAR ====================
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem cartItem = new JMenuItem("🛒 View Cart (" + cart.size() + ")");
        JMenuItem adminItem = new JMenuItem("⚙️ Admin Panel");
        JMenuItem logoutItem = new JMenuItem("Logout");

        cartItem.addActionListener(e -> showCart());
        adminItem.addActionListener(e -> showAdminPanel());
        adminItem.setEnabled(user.isAdmin());
        logoutItem.addActionListener(e -> logout());

        menu.add(cartItem);
        menu.add(adminItem);
        menu.addSeparator();
        menu.add(logoutItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // ==================== TOP PANEL ====================
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        searchField = new JTextField(25);
        JButton searchBtn = new JButton("Search");
        String[] categories = {"All", "Shirt", "Pants", "Dress", "Jacket"};
        categoryBox = new JComboBox<>(categories);

        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchBtn);
        topPanel.add(new JLabel("   Category:"));
        topPanel.add(categoryBox);

        // ==================== PRODUCT TABLE ====================
        String[] columns = {"ID", "Product Name", "Category", "Price ($)", "Size", "Stock"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table non-editable
            }
        };

        productTable = new JTable(tableModel);
        productTable.setRowHeight(30);
        productTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        productTable.getColumnModel().getColumn(1).setPreferredWidth(250);
        productTable.getColumnModel().getColumn(3).setPreferredWidth(80);

        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Available Products"));

        // ==================== BOTTOM PANEL ====================
        JPanel bottomPanel = new JPanel();
        JButton addToCartBtn = new JButton("🛒 Add Selected Item to Cart");
        addToCartBtn.setFont(new Font("Arial", Font.BOLD, 14));
        bottomPanel.add(addToCartBtn);

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Load products into table
        refreshTable(allProducts);

        // ==================== ACTIONS ====================
        searchBtn.addActionListener(e -> filterProducts());
        categoryBox.addActionListener(e -> filterProducts());

        addToCartBtn.addActionListener(e -> addToCart());
    }

    private void loadSampleProducts() {
        allProducts.add(new Product(1, "Slim Fit Oxford Shirt", "Shirt", 49.99, "M", "", 45));
        allProducts.add(new Product(2, "Classic Denim Jeans", "Pants", 79.99, "32", "", 30));
        allProducts.add(new Product(3, "Floral Summer Dress", "Dress", 59.99, "S", "", 20));
        allProducts.add(new Product(4, "Black Leather Jacket", "Jacket", 149.99, "L", "", 12));
        allProducts.add(new Product(5, "Chino Casual Pants", "Pants", 54.99, "30", "", 35));
        allProducts.add(new Product(6, "White Formal Shirt", "Shirt", 39.99, "L", "", 50));
        allProducts.add(new Product(7, "Denim Jacket", "Jacket", 89.99, "M", "", 18));
    }

    private void refreshTable(List<Product> products) {
        tableModel.setRowCount(0); // Clear table
        for (Product p : products) {
            Object[] row = {
                p.getId(),
                p.getName(),
                p.getCategory(),
                String.format("%.2f", p.getPrice()),
                p.getSize(),
                p.getStock()
            };
            tableModel.addRow(row);
        }
    }

    private void filterProducts() {
        String query = searchField.getText().toLowerCase().trim();
        String selectedCategory = (String) categoryBox.getSelectedItem();

        List<Product> filtered = new ArrayList<>();

        for (Product p : allProducts) {
            boolean nameMatch = p.getName().toLowerCase().contains(query);
            boolean categoryMatch = selectedCategory.equals("All") || p.getCategory().equals(selectedCategory);

            if (nameMatch && categoryMatch) {
                filtered.add(p);
            }
        }
        refreshTable(filtered);
    }

    private void addToCart() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product from the table!", 
                        "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int productId = (int) tableModel.getValueAt(selectedRow, 0);
        Product selectedProduct = null;

        for (Product p : allProducts) {
            if (p.getId() == productId) {
                selectedProduct = p;
                break;
            }
        }

        if (selectedProduct != null && selectedProduct.getStock() > 0) {
            cart.add(selectedProduct);
            JOptionPane.showMessageDialog(this, selectedProduct.getName() + " added to cart!", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showCart() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!", "Cart", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        new CartFrame(cart, this).setVisible(true);
    }

    private void showAdminPanel() {
        if (currentUser.isAdmin()) {
            new AdminPanel(this).setVisible(true);
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Logout and return to login?", 
                        "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }

    public List<Product> getCart() {
        return cart;
    }
}