package com.library.model;

public interface Borrowable {
    boolean isBorrowed();
    void borrow(String name);
    void returnItem();
    //diri dapita kay second sa pag hemo and diri kay ang mga interface sa borrowable ug string name
}
