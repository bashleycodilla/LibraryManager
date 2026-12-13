package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

public class Library{
    private List<LibraryItem> items;

    public Library(){
        this.items = new ArrayList<>();
    }

    public void addItem(LibraryItem item){
        if(item != null && findById(item.getId()) == null){
            items.add(item);
        }
    }

    public boolean removeItemById(String id){
        return items.removeIf(item -> item.getId().equals(id));
    }

    public LibraryItem findById(String id){
        for(LibraryItem item : items){
            if(item.getId().equals(id)){
                return item;
            }
        }
        return null;
    }

    public List<LibraryItem> search(String query){
        String q = query == null ? "" : query.trim().toLowerCase();

        List<LibraryItem> results = new ArrayList<>();
        for(LibraryItem item : items){
            boolean matchTitle = item.getTitle().toLowerCase().contains(q);
            boolean matchCreator = item.getDisplayCreator().toLowerCase().contains(q);
            if(q.isEmpty() || matchTitle || matchCreator){
                results.add(item);
            }
        }
        return results;
    }

    public List<LibraryItem> getAllItems(){
        return new ArrayList<>(items);
    }
}