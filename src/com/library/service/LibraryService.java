package com.library.service;
import java.util.ArrayList;

import com.library.model.Book;
import com.library.exception.BookNotFoundException;
public class LibraryService {

    private ArrayList<Book> books =
            new ArrayList<>();

    public void addBook(Book book) {

        books.add(book);

        System.out.println(
                "Book Added Successfully");
    }

    public void displayBooks() {

        if(books.isEmpty()) {

            System.out.println(
                    "No Books Available");
            return;
        }

        books.forEach(System.out::println);
    }

    public Book searchBook(int id)
            throws BookNotFoundException {

        for(Book book : books) {

            if(book.getBookId() == id) {

                return book;
            }
        }

        throw new BookNotFoundException(
                "Book Not Found");
    }

    public void deleteBook(int id)
            throws BookNotFoundException {

        Book book = searchBook(id);

        books.remove(book);

        System.out.println(
                "Book Deleted");
    }

    public ArrayList<Book> getBooks() {
        return books;
    }
}
