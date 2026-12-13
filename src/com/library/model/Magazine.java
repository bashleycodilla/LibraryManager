package com.library.model;

public class Magazine extends LibraryItem{
    private int issueNumber;

    public Magazine(String id, String title, int year, int issueNumber){
        super(id, title, year);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber(){
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber){
        this.issueNumber = issueNumber;
    }

    @Override
    public String getDetails(){
        return "Magazine: " + getTitle() + " Issue #" + issueNumber + " (" + getYear() + ")";
    }

    @Override
    public String getDisplayStatus(){
        return "Available";
    }

    @Override
    public String getDisplayGenre(){
        return "Magazine";
    }

    @Override
    public String getDisplayCreator(){
        return "Issue #" + issueNumber;
    }

    @Override
    public String toString(){
        return getDetails();
    }
}