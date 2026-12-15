package com.library.ui;

import com.library.model.*;
import java.awt.GridLayout;
import  javax.swing.*;
//diri tanan kay apg ang mga user types sa mga item details
public class ItemFormPanel extends JPanel{
    private JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private JTextField titleField = new JTextField();
    private JTextField yearField = new JTextField();
    private JTextField detailField = new JTextField();

    public ItemFormPanel() { // diri ang class nga panel
        setLayout(new GridLayout(4, 2));
        add(new JLabel("Type"));
        add(typeBox);
        add(new JLabel("Title"));
        add(titleField);
        add(new JLabel("Year:"));
        add(yearField);
        add(new JLabel("Author/Issue:"));
        add(detailField);
    }
    public LibraryItem readForm() {
        String title = titleField.getText();
        int year = Integer.parseInt(yearField.getText());
        if (typeBox.getSelectedItem().equals("Book")) {
            return new Book(title, year, detailField.getText());
        }

        return new Magazine(title, year, Integer.parseInt(detailField.getText()));
    }
    public void clearForm() { // diri kay an g empty box back
        titleField.setText("");
        yearField.setText("");
        detailField.setText("");
    }
}
