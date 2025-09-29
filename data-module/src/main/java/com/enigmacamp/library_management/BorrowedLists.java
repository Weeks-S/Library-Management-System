package com.enigmacamp.library_management;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BorrowedLists {
    private List<String[]> borrowList = new ArrayList<>();

    public BorrowedLists(){};

    public void borrow(User user, Book book) {
        borrowList.add(new String[]{user.nama(), book.getTitle()});
    }

    public void getBorrowList() {
        for(String[] borrow : borrowList){
            System.out.println(Arrays.toString(borrow));
        }
    }
}
