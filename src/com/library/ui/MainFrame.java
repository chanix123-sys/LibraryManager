package com.library.ui;

import com.library.model.*;                      // <- gives us Book, Magazine, LibraryItem
import com.library.service.Library;              // <- the class that stores all items
import java.awt.*;                               // <- for BorderLayout
import java.util.ArrayList;                      // <- for the list of items
import javax.swing.*;                            // <- JFrame, JButton, JTable, JOptionPane
import javax.swing.table.DefaultTableModel;      // <- the data behind the table

public class MainFrame extends JFrame {          // <- extends JFrame = this class IS a window
    private Library library = new Library();
    private ArrayList<LibraryItem> shown = new ArrayList<>();  // diri ang  items nga makita sa  table

    private ItemFormPanel form = new ItemFormPanel();          // mga form (type, title, year, author/issue)
    private JTextField searchField = new JTextField(15);       // diri ang mga search box, 15 characters wide

    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"Type", "Title", "Year", "Author/Issue", "Borrower"}, 0);
    private JTable table = new JTable(model);

    public MainFrame() {
        setTitle("Library Manager");
        setSize(900, 500);                       // diri ang width and height
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());           // diri ang layout sa  NORTH, CENTER, SOUTH

        // search bar
        JButton searchButton = new JButton("Search");
        JPanel searchPanel = new JPanel();       // mga small box
        searchPanel.add(new JLabel("Search title:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);           // the Search button goes beside the box

        JPanel topPanel = new JPanel(new BorderLayout());   // the box that holds the form and search bar
        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);      //diri ang search box
        add(topPanel, BorderLayout.NORTH);

        // table
        table.setDefaultEditor(Object.class, null);
        add(new JScrollPane(table), BorderLayout.CENTER);// diri ang  JScrollPane para  scroll bar, CENTER

        JButton addButton = new JButton("Add Item");     //diri tanan kay text
        JButton editButton = new JButton("Edit Item");
        JButton deleteButton = new JButton("Delete Item");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton clearButton = new JButton("Clear");

        addButton.addActionListener(e -> addItem());
        editButton.addActionListener(e -> editItem());
        deleteButton.addActionListener(e -> deleteItem());
        borrowButton.addActionListener(e -> borrowItem());
        returnButton.addActionListener(e -> returnItem());
        searchButton.addActionListener(e -> showItems(library.search(searchField.getText())));  // <- search, then show only the results
        clearButton.addActionListener(e -> {
            searchField.setText("");                 //empty the search box
            form.clearForm();                        // empty the form
            refreshTable();                          //show all items again
        });

        JPanel buttons = new JPanel();               // mga box for the buttons
        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(borrowButton);
        buttons.add(returnButton);
        buttons.add(clearButton);
        add(buttons, BorderLayout.SOUTH);            // mga buttons sa bottom
    }

    private LibraryItem readInput() {
        try {
            return form.readForm();                  // <- ma fail if ang input is bati
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year and issue must be numbers.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());  // mo  shows ang mga  message  setter
        }
        return null;                                 // null diri
    }

    private LibraryItem getSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item first.");
            return null;
        }
        return shown.get(row);                       //mga item row
    }

    private void addItem() {
        LibraryItem item = readInput();              // <- get the item from the form
        if (item != null) {
            library.add(item);
            form.clearForm();                        // <- empty diri nga form
            refreshTable();                          // update sa table
        }
    }

    private void editItem() {
        LibraryItem oldItem = getSelected();
        if (oldItem == null) return;

        LibraryItem newItem = readInput();
        if (newItem != null) {
            library.update(oldItem, newItem);        //replace old with new
            form.clearForm();
            refreshTable();
        }
    }

    private void deleteItem() {
        LibraryItem item = getSelected();
        if (item == null) return;

        int choice = JOptionPane.showConfirmDialog(this, "Delete this item?",
                "Confirm", JOptionPane.YES_NO_OPTION);   // diri mo ask ug asks Yes or No
        if (choice == JOptionPane.YES_OPTION) {          //mo delete if they clicked Yes
            library.remove(item);
            refreshTable();
        }
    }

    private void borrowItem() {
        LibraryItem item = getSelected();
        if (item == null) return;

        if (item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "Already borrowed.");
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");  // <- asks for a name
        if (name != null && !name.trim().isEmpty()) {
            item.borrow(name);
            refreshTable();
        }
    }

    private void returnItem() {
        LibraryItem item = getSelected();
        if (item == null) return;

        if (!item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is not borrowed.");
            return;
        }
        item.returnItem();                           // ang  clears the borrower
        refreshTable();
    }

    private void refreshTable() {
        showItems(library.getAll());                 // mo show every item
    }

    private void showItems(ArrayList<LibraryItem> items) {
        shown = items;
        model.setRowCount(0);
        for (LibraryItem item : items) {             // mo go through each item
            model.addRow(new Object[]{item.getType(), item.getTitle(), item.getYear(),
                    item.getDetail(), item.getBorrower()});  // diri one row ne item
        }
    }
}