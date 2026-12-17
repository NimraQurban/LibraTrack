
package com.libratrack.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.model.Book;
import com.libratrack.repository.BookRepository;

class SearchServiceTest {

    private BookRepository bookRepository;
    private SearchService searchService;

    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        searchService = new SearchService(bookRepository);

        book1 = new Book(
                "B101", "Clean Code", "Robert Martin",
                "ISBN101", "Programming");

        book2 = new Book(
                "B102", "Java Basics", "James Gosling",
                "ISBN102", "Education");

        book3 = new Book(
                "B103", "Clean Architecture", "Robert Martin",
                "ISBN103", "Programming");

        when(bookRepository.getAllBooks())
                .thenReturn(List.of(book1, book2, book3));
    }

    @Test
    void testSearchByTitle() {
        List<Book> result = searchService.searchByTitle("Clean");

        assertEquals(2, result.size());
        assertTrue(result.contains(book1));
        assertTrue(result.contains(book3));
    }

    @Test
    void testSearchByTitleCaseInsensitive() {
        List<Book> result = searchService.searchByTitle("clean code");

        assertEquals(1, result.size());
        assertEquals("B101", result.get(0).getBookId());
    }

    @Test
    void testSearchByAuthor() {
        List<Book> result =
                searchService.searchByAuthor("Robert Martin");

        assertEquals(2, result.size());
        assertTrue(result.contains(book1));
        assertTrue(result.contains(book3));
    }

    @Test
    void testSearchByAuthorCaseInsensitive() {
        List<Book> result =
                searchService.searchByAuthor("james");

        assertEquals(1, result.size());
        assertEquals("B102", result.get(0).getBookId());
    }

    @Test
    void testSearchByCategory() {
        List<Book> result =
                searchService.searchByCategory("Programming");

        assertEquals(2, result.size());
        assertTrue(result.contains(book1));
        assertTrue(result.contains(book3));
    }

    @Test
    void testSearchByCategoryCaseInsensitive() {
        List<Book> result =
                searchService.searchByCategory("education");

        assertEquals(1, result.size());
        assertEquals("B102", result.get(0).getBookId());
    }

    @Test
    void testSearchWithNullKeywordReturnsAllBooks() {
        List<Book> result = searchService.searchByTitle(null);

        assertEquals(3, result.size());
    }

    @Test
    void testSearchWithBlankKeywordReturnsAllBooks() {
        List<Book> result = searchService.searchByTitle("   ");

        assertEquals(3, result.size());
    }

    @Test
    void testSearchWithLeadingAndTrailingSpaces() {
        List<Book> result =
                searchService.searchByTitle("  Clean Code  ");

        assertEquals(1, result.size());
        assertSame(book1, result.get(0));
    }

    @Test
    void testSearchWithNoMatchingResult() {
        List<Book> result =
                searchService.searchByTitle("Python");

        assertTrue(result.isEmpty());
    }
}