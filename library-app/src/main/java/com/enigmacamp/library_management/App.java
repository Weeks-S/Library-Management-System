package com.enigmacamp.library_management;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        BookRepo bookRepo = new BookRepo();
        BorrowedLists borrowedLists = new BorrowedLists();

        BookService bookService = new BookService(bookRepo);
        User user = new User("Tri");
        BorrowService borrow = new BorrowService(borrowedLists, bookRepo);

        bookService.createNewBook(new Book("Harry Potter", "JK. Rowling"));
        bookService.createNewBook(new Book("Bumi", "Tere Liye"));
        bookService.createNewBook(new Book("The 48 Laws Of Power", "Robert Greene"));
        System.out.println(bookService.findBook());
        System.out.println(bookService.findBookById(1));

        borrow.borrow(user, 2);
        System.out.println(bookService.findBookById(2));
        borrowedLists.getBorrowList();
        borrow.borrow(user, 5);
    }
}
