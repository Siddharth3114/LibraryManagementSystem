package com.librarymanagement;

import com.librarymanagement.dao.BookDAO;
import com.librarymanagement.model.Book;

public class Main {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();

        // Step 1: Create a new book
        Book newBook = new Book(0, "The Pragmatic Programmer", "Andy Hunt", 3, 3);

        // Step 2: Add it to the database
        bookDAO.addBook(newBook);
        System.out.println("✅ Book inserted!");

        // Step 3: Retrieve it (assuming it's the last inserted one, you may need to check the ID)
        Book fetchedBook = bookDAO.getBookById(1); // Change ID if needed
        if (fetchedBook != null) {
            System.out.println("📘 Retrieved: " + fetchedBook);
        } else {
            System.out.println("❌ Book not found!");
        }
    }
}


