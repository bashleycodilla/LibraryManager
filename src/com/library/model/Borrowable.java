package com.library.model;

public interface Borrowable{
    public void borrow(String borrower);
    public void returnItem();
    public boolean isBorrowed();
}
