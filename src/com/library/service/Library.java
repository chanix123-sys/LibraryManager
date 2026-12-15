package com.library.service;

 import java.util.ArrayList;
 import com.library.model.LibraryItem;

public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>(); // diri dapita ang ma store tanan book ug ang mga magazine sad

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void remove(LibraryItem item) {
        items.remove(item);
    }

    public void update(LibraryItem oldItem, LibraryItem newItem) {
        newItem.borrow(oldItem.getBorrower());
        items.set(items.indexOf(oldItem), newItem);
    }

    public ArrayList<LibraryItem> getAll() {
        return items;

        //diri mag arrylist tas items
    }
//diri kay ang mga empty list
    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();
        for(LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
             results.add(item);
            }
        }

        return results;
    }
}
