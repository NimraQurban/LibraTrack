package com.libratrack.repository;

import java.util.List;
import java.util.Optional;

import com.libratrack.model.Book;

public interface BookRepository {

    void addBook(Book book);

    Optional<Book> findBookById(String bookId);

    List<Book> getAllBooks();

    void updateBook(Book book);

    void deleteBook(String bookId);
}