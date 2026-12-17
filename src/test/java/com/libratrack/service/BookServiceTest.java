package com.libratrack.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.exception.BookNotFoundException;
import com.libratrack.exception.ValidationException;
import com.libratrack.model.Book;
import com.libratrack.repository.BookRepository;

class BookServiceTest {

    private BookRepository bookRepository;
    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        bookService = new BookService(bookRepository);
    }

    @Test
    void testGetAllBooks() {
        Book book = new Book(
                "B001", "Clean Code", "Robert Martin",
                "9780132350884", "Programming"
        );

        when(bookRepository.getAllBooks())
                .thenReturn(List.of(book));

        List<Book> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }

    @Test
    void testAddBook() {
        Book book = new Book(
                "B002", "Java Programming", "James Gosling",
                "9781234567890", "Programming"
        );

        bookService.addBook(book);

        verify(bookRepository).addBook(book);
    }

    @Test
    void testGetBookByIdNotFound() {
        when(bookRepository.findBookById("B999"))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.getBookById("B999")
        );
    }

    @Test
    void testDeleteBook() {
        Book book = new Book(
                "B003", "Effective Java", "Joshua Bloch",
                "9780134685991", "Programming"
        );

        when(bookRepository.findBookById("B003"))
                .thenReturn(Optional.of(book));

        bookService.deleteBook("B003");

        verify(bookRepository).deleteBook("B003");
    }

    @Test
    void testAddNullBook() {
        assertThrows(
                ValidationException.class,
                () -> bookService.addBook(null)
        );
    }

    @Test
    void testAddBookWithBlankId() {
        Book book = new Book(
                "", "Java Basics", "John Smith",
                "9781234567890", "Programming"
        );

        assertThrows(
                ValidationException.class,
                () -> bookService.addBook(book)
        );
    }
}