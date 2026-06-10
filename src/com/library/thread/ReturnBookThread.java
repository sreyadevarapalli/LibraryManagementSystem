package com.library.thread;

import com.library.model.Book;

public class ReturnBookThread extends Thread {

    private Book book;

    public ReturnBookThread(Book book) {
        this.book = book;
    }

    @Override
    public void run() {

        synchronized (book) {

            book.setQuantity(
                    book.getQuantity() + 1);

            System.out.println(
                    Thread.currentThread().getName()
                            + " Returned Book: "
                            + book.getTitle());

            System.out.println(
                    "Available Quantity: "
                            + book.getQuantity());
        }
    }
}