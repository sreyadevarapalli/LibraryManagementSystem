package com.library.main;
import java.util.Scanner;

import com.library.model.Book;
import com.library.service.LibraryService;
import com.library.service.SerializationService;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryService service =
                new LibraryService();

        while(true) {

            System.out.println(
                    "\n===== LIBRARY SYSTEM =====");

            System.out.println(
                    "1. Add Book");

            System.out.println(
                    "2. Display Books");

            System.out.println(
                    "3. Search Book");

            System.out.println(
                    "4. Delete Book");

            System.out.println(
                    "5. Save Books");

            System.out.println(
                    "6. Exit");

            System.out.print(
                    "Enter Choice: ");

            int choice = sc.nextInt();

            try {

                switch(choice) {

                    case 1:

                        System.out.print(
                                "Book ID: ");

                        int id =
                                sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                                "Title: ");

                        String title =
                                sc.nextLine();

                        System.out.print(
                                "Author: ");

                        String author =
                                sc.nextLine();

                        System.out.print(
                                "Price: ");

                        double price =
                                sc.nextDouble();

                        System.out.print(
                                "Quantity: ");

                        int qty =
                                sc.nextInt();

                        service.addBook(
                                new Book(
                                        id,
                                        title,
                                        author,
                                        price,
                                        qty));

                        break;

                    case 2:

                        service.displayBooks();

                        break;

                    case 3:

                        System.out.print(
                                "Enter ID: ");

                        int searchId =
                                sc.nextInt();

                        System.out.println(
                                service.searchBook(
                                        searchId));

                        break;

                    case 4:

                        System.out.print(
                                "Enter ID: ");

                        int deleteId =
                                sc.nextInt();

                        service.deleteBook(
                                deleteId);

                        break;

                    case 5:

                        SerializationService
                                .saveBooks(
                                        service.getBooks());

                        break;

                    case 6:

                        System.exit(0);

                    default:

                        System.out.println(
                                "Invalid Choice");
                }

            } catch(Exception e) {

                System.out.println(
                        e.getMessage());
            }
        }
    }
}