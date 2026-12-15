package com.library;

 import com.library.model.Book;
 import com.library.service.Library;
 import com.library.ui.MainFrame;
 import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.add(new Book("Java Basics", 2021, "Juan Deluz reyes"));
        System.out.println("Search results: " + lib.search("java").size());
        SwingUtilities.invokeLater( () -> new MainFrame() .setVisible(true));
    }
}

// diri ang main nako ug ang connection sa mainframe and tanan library
