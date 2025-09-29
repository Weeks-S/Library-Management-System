package com.enigmacamp.library_management;

import java.util.ArrayList;
import java.util.List;

public class BorrowedLists {
    private List<String[]> borrowList = new ArrayList<>();

    public void borrow(User user, Book book) {
        borrowList.add(new String[]{user.nama(), book.getTitle()});
    }

    public List<String[]> getBorrowList() {
        return borrowList;
    }
}
