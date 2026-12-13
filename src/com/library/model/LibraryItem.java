package com.library.model;

import java.time.LocalDate;

public abstract class LibraryItem{
    public static final int MIN_YEAR = 1450;

    private String id;
    private String title;
    private int year;

    public LibraryItem(String id, String title, int year){
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        this.year = year;
    }

    public static int getCurrentYear(){
        return LocalDate.now().getYear();
    }

    public abstract String getDetails();
    public abstract String getDisplayStatus();
    public abstract String getDisplayGenre();
    public abstract String getDisplayCreator();

    @Override
    public String toString(){
        return title + " (" + year + ")";
    }
}