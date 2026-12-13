package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowerName;

    public Book(String id, String title, int year, String author, String genre){
        super(id, title, year);
        this.author = author;
        this.genre = genre;
        this.borrowed = false;
        this.borrowerName = "";
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public String getGenre(){
        return genre;
    }

    public void setGenre(String genre){
        this.genre = genre;
    }

    @Override
    public void borrow(String borrower){
        this.borrowed = true;
        this.borrowerName = borrower;
    }

    @Override
    public void returnItem(){
        this.borrowed = false;
        this.borrowerName = "";
    }

    @Override
    public boolean isBorrowed(){
        return borrowed;
    }

    @Override
    public String getDetails(){
        return "Book: " + getTitle() + " by " + author + " (" + getYear() + ")";
    }

    @Override
    public String getDisplayStatus(){
        if(borrowed){
            return borrowerName == null || borrowerName.isEmpty() ? "Borrowed" : "Borrowed (" + borrowerName + ")";
        }
        return "Available";
    }

    @Override
    public String getDisplayGenre(){
        return genre;
    }

    @Override
    public String getDisplayCreator(){
        return author;
    }

    @Override
    public String toString(){
        return getDetails();
    }
}