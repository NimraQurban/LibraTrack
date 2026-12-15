package com.libratrack.service;

import java.util.List;

import com.libratrack.exception.BookNotFoundException;
import com.libratrack.exception.ValidationException;
import com.libratrack.model.Book;
import com.libratrack.repository.BookRepository;

public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new ValidationException("Book cannot be empty.");
        }

        if (book.getBookId() == null || book.getBookId().isBlank()) {
            throw new ValidationException("Book ID is required.");
        }

        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new ValidationException("Book title is required.");
        }

        bookRepository.addBook(book);
    }

    public Book getBookById(String bookId) {
        return bookRepository.findBookById(bookId)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found: " + bookId));
    }

    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }

    public void deleteBook(String bookId) {
        getBookById(bookId);
        bookRepository.deleteBook(bookId);
    }
}