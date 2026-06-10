package com.library.service;

import com.library.model.Book;
import java.util.ArrayList;
import java.io.*;


public class SerializationService {

    public static void saveBooks(
            ArrayList<Book> books)
            throws IOException {

        ObjectOutputStream oos =
                new ObjectOutputStream(
                        new FileOutputStream(
                                "library.dat"));

        oos.writeObject(books);

        oos.close();

        System.out.println(
                "Books Saved");
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Book>
    loadBooks()
            throws IOException,
            ClassNotFoundException {

        ObjectInputStream ois =
                new ObjectInputStream(
                        new FileInputStream(
                                "library.dat"));

        ArrayList<Book> books =
                (ArrayList<Book>)
                        ois.readObject();

        ois.close();

        return books;
    }
}
