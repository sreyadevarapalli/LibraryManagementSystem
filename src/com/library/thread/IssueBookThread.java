package com.library.thread;

import com.library.model.Book;

public class IssueBookThread extends Thread {

    private Book book;

    public IssueBookThread(Book book) {
        this.book = book;
    }

    @Override
    public void run() {

        synchronized(book) {

            if(book.getQuantity() > 0) {

                book.setQuantity(
                        book.getQuantity() - 1);

                System.out.println(
                        "Issued: " + book.getTitle());

                System.out.println(
                        "Remaining Quantity: "
                        + book.getQuantity());
            }
        }
    }
}