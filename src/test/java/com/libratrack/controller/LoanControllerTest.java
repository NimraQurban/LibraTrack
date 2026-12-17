
package com.libratrack.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.model.Loan;
import com.libratrack.service.LoanService;

class LoanControllerTest {

    private LoanService loanService;
    private LoanController loanController;

    @BeforeEach
    void setUp() {
        loanService = mock(LoanService.class);
        loanController = new LoanController(loanService);
    }

    @Test
    void testIssueBook() {
        Loan loan = mock(Loan.class);

        loanController.issueBook(loan);

        verify(loanService).issueBook(loan);
    }

    @Test
    void testReturnBook() {
        loanController.returnBook("L001");

        verify(loanService).returnBook("L001");
    }

    @Test
    void testGetAllLoans() {
        List<Loan> loans = List.of(
                mock(Loan.class),
                mock(Loan.class)
        );

        when(loanService.getAllLoans()).thenReturn(loans);

        List<Loan> result = loanController.getAllLoans();

        assertEquals(2, result.size());
        assertSame(loans, result);
        verify(loanService).getAllLoans();
    }

    @Test
    void testGetActiveLoans() {
        List<Loan> loans = List.of(mock(Loan.class));

        when(loanService.getActiveLoans()).thenReturn(loans);

        List<Loan> result = loanController.getActiveLoans();

        assertEquals(1, result.size());
        assertSame(loans, result);
        verify(loanService).getActiveLoans();
    }
}
