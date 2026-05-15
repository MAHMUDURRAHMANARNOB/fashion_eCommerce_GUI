package com.fashion.ecommerce.main;

import com.fashion.ecommerce.models.Product;
import javax.swing.*;
import java.awt.*;

public class ProductRenderer extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, 
            int index, boolean isSelected, boolean cellHasFocus) {

        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

        if (value instanceof Product) {
            Product p = (Product) value;
            setText("<html><b>" + p.getName() + "</b> | " 
                    + p.getCategory() + " | <b>$" + p.getPrice() 
                    + "</b> | Size: " + p.getSize() + "</html>");
        }
        return this;
    }
}