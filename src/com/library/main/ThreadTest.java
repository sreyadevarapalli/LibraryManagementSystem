package com.library.main;

import com.library.model.Book;
import com.library.thread.IssueBookThread;
import com.library.thread.ReturnBookThread;

public class ThreadTest {

    public static void main(String[] args) {

        Book book =
                new Book(
                        101,
                        "Java Programming",
                        "James Gosling",
                        500,
                        5);

        IssueBookThread issue1 =
                new IssueBookThread(book);

        ReturnBookThread return1 =
                new ReturnBookThread(book);

        issue1.start();
        return1.start();
    }
}