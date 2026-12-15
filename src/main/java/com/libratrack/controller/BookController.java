package com.libratrack.controller;

import java.util.List;

import com.libratrack.model.Book;
import com.libratrack.service.BookService;

public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public void addBook(Book book) {
        bookService.addBook(book);
    }

    public Book searchBook(String bookId) {
        return bookService.getBookById(bookId);
    }

    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    public void deleteBook(String bookId) {
        bookService.deleteBook(bookId);
    }
}