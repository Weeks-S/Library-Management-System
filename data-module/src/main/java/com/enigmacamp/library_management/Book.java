package com.enigmacamp.library_management;

public class Book{
    static int nextID = 1;
    private int id;
    private String title;
    private String author;
    private boolean borrow;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isBorrow() {
        return borrow;
    }

    public void setBorrow(boolean borrow) {
        this.borrow = borrow;
    }

    public Book (String title, String author){
        this.id = nextID++;
        this.title = title;
        this.author = author;
        this.borrow = false;
    }


    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", borrow=" + borrow +
                '}';
    }
}
