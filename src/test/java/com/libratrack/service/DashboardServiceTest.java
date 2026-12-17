package com.libratrack.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.model.Book;
import com.libratrack.repository.BookRepository;
import com.libratrack.repository.LoanRepository;

class DashboardServiceTest {

    private BookRepository bookRepository;
    private LoanRepository loanRepository;
    private DashboardService dashboardService;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        loanRepository = mock(LoanRepository.class);

        dashboardService = new DashboardService(
                bookRepository,
                loanRepository
        );
    }

    @Test
    void testGetTotalBooks() {
        when(bookRepository.getAllBooks()).thenReturn(
                List.of(
                        mock(Book.class),
                        mock(Book.class),
                        mock(Book.class)
                )
        );

        assertEquals(3, dashboardService.getTotalBooks());
    }

    @Test
    void testGetTotalBooksWhenEmpty() {
        when(bookRepository.getAllBooks()).thenReturn(List.of());

        assertEquals(0, dashboardService.getTotalBooks());
    }

    @Test
    void testGetAvailableBooks() {
        Book book1 = mock(Book.class);
        Book book2 = mock(Book.class);
        Book book3 = mock(Book.class);

        when(book1.isAvailable()).thenReturn(true);
        when(book2.isAvailable()).thenReturn(false);
        when(book3.isAvailable()).thenReturn(true);

        when(bookRepository.getAllBooks()).thenReturn(
                List.of(book1, book2, book3)
        );

        assertEquals(2, dashboardService.getAvailableBooks());
    }

    @Test
    void testGetAvailableBooksWhenNoneAvailable() {
        Book book1 = mock(Book.class);
        Book book2 = mock(Book.class);

        when(book1.isAvailable()).thenReturn(false);
        when(book2.isAvailable()).thenReturn(false);

        when(bookRepository.getAllBooks()).thenReturn(
                List.of(book1, book2)
        );

        assertEquals(0, dashboardService.getAvailableBooks());
    }

    @Test
    void testGetIssuedBooks() {
        when(loanRepository.getActiveLoans()).thenReturn(
                List.of(
                        mock(com.libratrack.model.Loan.class),
                        mock(com.libratrack.model.Loan.class)
                )
        );

        assertEquals(2, dashboardService.getIssuedBooks());
    }

    @Test
    void testGetIssuedBooksWhenEmpty() {
        when(loanRepository.getActiveLoans()).thenReturn(List.of());

        assertEquals(0, dashboardService.getIssuedBooks());
    }
}