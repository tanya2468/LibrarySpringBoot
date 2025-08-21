package com.example.LibraryManagement.service;

import com.example.LibraryManagement.model.Book;
import com.example.LibraryManagement.repository.BookRepository;
import com.example.LibraryManagement.service.exception.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private static final Logger logger = LoggerFactory.getLogger(BookServiceImpl.class);

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        logger.info("Fetching all books");
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + id));
    }

    @Override
    public Book addBook(Book book) {
        logger.info("Adding book: {}", book.getTitle());
        return bookRepository.save(book);
    }

    @Override
    public Book borrowBook(Long id) {
        Book book = getBookById(id);
        if (book.isBorrowed()) {
            logger.error("Book already borrowed: {}", id);
            throw new BookAlreadyBorrowedException("Book is already borrowed");
        }
        book.setBorrowed(true);
        return bookRepository.save(book);
    }

    @Override
    public Book returnBook(Long id) {
        Book book = getBookById(id);
        if (!book.isBorrowed()) {
            logger.error("Book is not borrowed: {}", id);
            throw new IllegalStateException("Book is not borrowed");
        }
        book.setBorrowed(false);
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    @Override
    public Book updateBook(Book book) {
        return null;
    }
}