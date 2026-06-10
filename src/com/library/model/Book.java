package com.library.model;

import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookId;
    private String title;
    private String author;
    private double price;
    private int quantity;

    public Book(int bookId,
                String title,
                String author,
                double price,
                int quantity) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {

        return "Book ID=" + bookId +
               ", Title='" + title + '\'' +
               ", Author='" + author + '\'' +
               ", Price=" + price +
               ", Quantity=" + quantity;
    }
}