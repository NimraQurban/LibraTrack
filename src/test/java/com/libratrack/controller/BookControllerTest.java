
package com.libratrack.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.model.Book;
import com.libratrack.service.BookService;

class BookControllerTest {

    private BookService bookService;
    private BookController bookController;

    @BeforeEach
    void setUp() {
        bookService = mock(BookService.class);
        bookController = new BookController(bookService);
    }

    @Test
    void testAddBook() {
        Book book = mock(Book.class);

        bookController.addBook(book);

        verify(bookService).addBook(book);
    }

    @Test
    void testSearchBook() {
        Book book = mock(Book.class);
        when(bookService.getBookById("B001")).thenReturn(book);

        Book result = bookController.searchBook("B001");

        assertSame(book, result);
        verify(bookService).getBookById("B001");
    }

    @Test
    void testGetAllBooks() {
        List<Book> books = List.of(
                mock(Book.class),
                mock(Book.class)
        );

        when(bookService.getAllBooks()).thenReturn(books);

        List<Book> result = bookController.getAllBooks();

        assertEquals(2, result.size());
        assertSame(books, result);
        verify(bookService).getAllBooks();
    }

    @Test
    void testDeleteBook() {
        bookController.deleteBook("B001");

        verify(bookService).deleteBook("B001");
    }
}
