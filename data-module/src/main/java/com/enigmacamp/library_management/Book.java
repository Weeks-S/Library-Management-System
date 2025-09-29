package com.enigmacamp.library_management;

public record Book (int id, String title, String author, boolean borrow){
    static int nextID = 1;

    public Book (String title, String author){
        this(nextID++, title, author, false);
    }
}
