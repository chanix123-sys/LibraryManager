package com.library.model;

public class Magazine extends LibraryItem {
    private int issue;

    public Magazine(String title, int year, int issue) {
        super(year, title);
        setIssue(issue);
    }
    public int getIssue() {
        return issue;
    }
    public void setIssue(int issue) {
        if (issue <= 0) {
            throw new IllegalArgumentException("The Issue number was not a valid.");

        }
        this.issue = issue;
        //same ra gehapon ug format libraryItem
    }

    public String getType() {
        return "Magazine";
    }

    public String getDetail() {
        return String.valueOf(issue);
        // mag char ta diri
    }
}
