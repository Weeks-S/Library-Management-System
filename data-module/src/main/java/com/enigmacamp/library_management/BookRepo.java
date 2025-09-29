package com.enigmacamp.library_management;

import java.util.ArrayList;
import java.util.List;

public class BookRepo {
    private List<Book> books = new ArrayList<>();

    public void create(Book book){
        books.add(book);
    }

    public List<Book> list(){
        return this.books;
    }

}
