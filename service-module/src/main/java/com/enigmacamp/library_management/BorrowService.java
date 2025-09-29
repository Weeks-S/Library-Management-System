package com.enigmacamp.library_management;

public class BorrowService {
    private BorrowedLists borrowedLists;
    private BookRepo bookRepo;

    public BorrowService( BorrowedLists borrowedLists, BookRepo bookRepo){
        this.borrowedLists = borrowedLists;
        this.bookRepo = bookRepo;
    }

    public void borrow(User user, int id){
        BookService bookService = new BookService(bookRepo);
        Book book = bookService.findBookById(id);
        borrowedLists.borrow(user, book);
        book.setBorrow(true);
    }


}
