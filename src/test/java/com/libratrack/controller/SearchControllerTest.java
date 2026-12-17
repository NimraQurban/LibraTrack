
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
import com.libratrack.service.SearchService;

class SearchControllerTest {

    private SearchService searchService;
    private SearchController searchController;

    @BeforeEach
    void setUp() {
        searchService = mock(SearchService.class);
        searchController = new SearchController(searchService);
    }

    @Test
    void testSearchByTitle() {
        List<Book> books = List.of(mock(Book.class));

        when(searchService.searchByTitle("Java")).thenReturn(books);

        List<Book> result = searchController.searchByTitle("Java");

        assertEquals(1, result.size());
        assertSame(books, result);
        verify(searchService).searchByTitle("Java");
    }

    @Test
    void testSearchByAuthor() {
        List<Book> books = List.of(mock(Book.class));

        when(searchService.searchByAuthor("Ali")).thenReturn(books);

        List<Book> result = searchController.searchByAuthor("Ali");

        assertEquals(1, result.size());
        assertSame(books, result);
        verify(searchService).searchByAuthor("Ali");
    }

    @Test
    void testSearchByCategory() {
        List<Book> books = List.of(mock(Book.class));

        when(searchService.searchByCategory("Science")).thenReturn(books);

        List<Book> result = searchController.searchByCategory("Science");

        assertEquals(1, result.size());
        assertSame(books, result);
        verify(searchService).searchByCategory("Science");
    }
}
