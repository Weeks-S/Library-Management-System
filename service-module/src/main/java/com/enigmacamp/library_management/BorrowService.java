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
        if(book == null) {
            System.out.println("Book not Found!");
            return;
        }

        if (!book.isBorrow()) {
            borrowedLists.borrow(user, book);
            book.setBorrow(true);
        }
        else{
            System.out.println("Book Borrowed!");
        }
    }


}
