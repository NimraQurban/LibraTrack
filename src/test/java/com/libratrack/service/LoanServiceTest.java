
package com.libratrack.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.exception.ValidationException;
import com.libratrack.model.Book;
import com.libratrack.model.Loan;
import com.libratrack.model.Student;
import com.libratrack.repository.BookRepository;
import com.libratrack.repository.LoanRepository;

class LoanServiceTest {

    private BookRepository bookRepository;
    private LoanRepository loanRepository;
    private LoanService loanService;

    private Book book;
    private Student student;
    private Loan loan;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        loanRepository = mock(LoanRepository.class);

        loanService = new LoanService(
                bookRepository, loanRepository);

        book = new Book(
                "B101", "Clean Code",
                "Robert Martin", "ISBN101", "Programming");

        student = new Student(
                "P101", "Ali", "ali@example.com",
                "03001234567", "22-SE-101", "SE");

        loan = new Loan(
                "L101", book, student,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 15));
    }

    @Test
    void testIssueBookSuccessfully() {
        when(bookRepository.findBookById("B101"))
                .thenReturn(Optional.of(book));

        loanService.issueBook(loan);

        assertFalse(book.isAvailable());
        verify(bookRepository).updateBook(book);
        verify(loanRepository).addLoan(loan);
    }

    @Test
    void testIssueNullLoan() {
        assertThrows(ValidationException.class,
                () -> loanService.issueBook(null));
    }

    @Test
    void testIssueLoanWithoutBook() {
        Loan invalidLoan = new Loan(
                "L102", null, student,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 15));

        assertThrows(ValidationException.class,
                () -> loanService.issueBook(invalidLoan));
    }

    @Test
    void testIssueLoanWithoutBorrower() {
        Loan invalidLoan = new Loan(
                "L103", book, null,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 15));

        assertThrows(ValidationException.class,
                () -> loanService.issueBook(invalidLoan));
    }

    @Test
    void testIssueLoanWithNullDates() {
        Loan invalidLoan = new Loan(
                "L104", book, student, null,
                LocalDate.of(2026, 12, 15));

        assertThrows(ValidationException.class,
                () -> loanService.issueBook(invalidLoan));
    }

    @Test
    void testIssueLoanWithDueDateBeforeIssueDate() {
        Loan invalidLoan = new Loan(
                "L105", book, student,
                LocalDate.of(2026, 12, 15),
                LocalDate.of(2026, 12, 1));

        assertThrows(ValidationException.class,
                () -> loanService.issueBook(invalidLoan));
    }

    @Test
    void testIssueBookThatDoesNotExist() {
        when(bookRepository.findBookById("B101"))
                .thenReturn(Optional.empty());

        assertThrows(ValidationException.class,
                () -> loanService.issueBook(loan));

        verify(bookRepository, never()).updateBook(any());
        verify(loanRepository, never()).addLoan(any());
    }

    @Test
    void testIssueUnavailableBook() {
        book.setAvailable(false);

        when(bookRepository.findBookById("B101"))
                .thenReturn(Optional.of(book));

        assertThrows(ValidationException.class,
                () -> loanService.issueBook(loan));

        verify(loanRepository, never()).addLoan(any());
    }

    @Test
    void testReturnBookSuccessfully() {
        when(loanRepository.findLoanById("L101"))
                .thenReturn(Optional.of(loan));

        loanService.returnBook("L101");

        assertTrue(loan.isReturned());
        assertTrue(book.isAvailable());
        assertEquals(LocalDate.now(), loan.getReturnDate());

        verify(bookRepository).updateBook(book);
        verify(loanRepository).updateLoan(loan);
    }

    @Test
    void testReturnLoanThatDoesNotExist() {
        when(loanRepository.findLoanById("UNKNOWN"))
                .thenReturn(Optional.empty());

        assertThrows(ValidationException.class,
                () -> loanService.returnBook("UNKNOWN"));
    }

    @Test
    void testReturnAlreadyReturnedBook() {
        loan.setReturnDate(LocalDate.now());

        when(loanRepository.findLoanById("L101"))
                .thenReturn(Optional.of(loan));

        assertThrows(ValidationException.class,
                () -> loanService.returnBook("L101"));

        verify(bookRepository, never()).updateBook(any());
        verify(loanRepository, never()).updateLoan(any());
    }

    @Test
    void testGetAllLoans() {
        when(loanRepository.getAllLoans())
                .thenReturn(List.of(loan));

        assertEquals(1, loanService.getAllLoans().size());
        verify(loanRepository).getAllLoans();
    }

    @Test
    void testGetActiveLoans() {
        when(loanRepository.getActiveLoans())
                .thenReturn(List.of(loan));

        assertEquals(1, loanService.getActiveLoans().size());
        verify(loanRepository).getActiveLoans();
    }
}