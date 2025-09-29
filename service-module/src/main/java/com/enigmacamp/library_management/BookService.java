package com.enigmacamp.library_management;

import java.util.List;

public class BookService {
    private final BookRepo bookRepo;
    public BookService(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    public void createNewBook(Book book) {
        this.bookRepo.create(book);
    }

    public List<Book> findBook() {
        return this.bookRepo.list();
    }

    public Book findBookById(int id) {
        for (Book book : this.findBook()) {
            if(book.getId() == id)
                return book;
        }
        return null;
    }
}
