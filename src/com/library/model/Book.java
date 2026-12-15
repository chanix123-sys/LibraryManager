package com.library.model;

public class Book extends LibraryItem {
private String author;

public Book(String title, int year, String author) {
super(year, title);
setAuthor(author);
}
public String getAuthor() {
    return author;
}
public void setAuthor(String author) {
    if (author.trim().isEmpty()) {
        throw new IllegalArgumentException("Author is empty.");
    }
    this.author = author;
}

public String getType() {
    return "Book";
}

public String getDetail() {
    return author;
}
// mana diri para sa author ug sa year next nasd
}
