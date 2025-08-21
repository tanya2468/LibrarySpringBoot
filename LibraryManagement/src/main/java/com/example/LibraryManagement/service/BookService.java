package com.example.LibraryManagement.service;

import com.example.LibraryManagement.model.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book addBook(Book book);
    Book borrowBook(Long id);
    Book returnBook(Long id);
    void deleteBook(Long id);
    // Book updateBook(Book book);


    Book updateBook(Book book);
}