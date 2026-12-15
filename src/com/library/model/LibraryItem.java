package com.library.model;

public abstract class LibraryItem implements Borrowable {
    private int year;
    private String title;
    private String borrower = "";//empty space ni diri para space

    public LibraryItem(int year, String title) {
        setYear(year);
        setTitle(title);
    }

    // diri ang mga getters
    public int getYear() {
        return year;
    }

    public String getTitle() {
        return title;
    }

    public String getBorrower() {
        return borrower;
    }

    //diri dapita mag buhat tag koan checking

    public void setTitle(String title) {
        if(title.equals("")) {
            throw new IllegalArgumentException("Title cannot be empty");

        }
        this.title = title;
        //diri ang title sonod ang year nasd

    }

    public void setYear(int year) {
        if(year <= 0) {
            throw new IllegalArgumentException("Please enter the correct year.");
    }
        this.year = year;
        //so mana ang year sa borrow nasd ta huhu youtube nasd
    }
    public void borrow(String name) {
        borrower = name;
    }
    public void returnItem() {
        borrower = ""; //para space space
    }
    public boolean isBorrowed() {
        if (borrower.equals("")) {
            return false;
        }

        return true;
    }
    public abstract String getType();
    public abstract String getDetail();

}

// mana diri tanan and check nasd
