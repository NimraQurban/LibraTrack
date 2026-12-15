package com.libratrack.service;

import java.util.List;
import java.util.Locale;

import com.libratrack.model.Book;
import com.libratrack.repository.BookRepository;

public class SearchService {

    private final BookRepository bookRepository;

    public SearchService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> searchByTitle(String title) {
        return searchBooks(title, "title");
    }

    public List<Book> searchByAuthor(String author) {
        return searchBooks(author, "author");
    }

    public List<Book> searchByCategory(String category) {
        return searchBooks(category, "category");
    }

    private List<Book> searchBooks(String keyword, String field) {

        if (keyword == null || keyword.isBlank()) {
            return bookRepository.getAllBooks();
        }

        String searchTerm = keyword.toLowerCase(Locale.ROOT).trim();

        return bookRepository.getAllBooks().stream()
                .filter(book -> {
                    String value;

                    switch (field) {
                        case "title":
                            value = book.getTitle();
                            break;
                        case "author":
                            value = book.getAuthor();
                            break;
                        case "category":
                            value = book.getCategory();
                            break;
                        default:
                            return false;
                    }

                    return value != null
                            && value.toLowerCase(Locale.ROOT)
                                    .contains(searchTerm);
                })
                .toList();
    }
}