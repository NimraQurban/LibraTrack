
package com.libratrack.service;

import java.time.LocalDate;
import java.util.List;

import com.libratrack.exception.ValidationException;
import com.libratrack.model.Book;
import com.libratrack.model.Loan;
import com.libratrack.model.Person;
import com.libratrack.repository.BookRepository;
import com.libratrack.repository.LoanRepository;
import com.libratrack.util.LoanEventManager;
import com.libratrack.util.NotificationLogger;

public class LoanService {

    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;
    private final LoanEventManager eventManager =
            new LoanEventManager();

    public LoanService(
            BookRepository bookRepository,
            LoanRepository loanRepository) {

        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;

        eventManager.addObserver(new NotificationLogger());
    }

    public void issueBook(Loan loan) {
        if (loan == null) {
            throw new ValidationException(
                    "Loan details are required.");
        }

        Book book = loan.getBook();
        Person borrower = loan.getBorrower();

        if (book == null || borrower == null) {
            throw new ValidationException(
                    "Book and borrower are required.");
        }

        if (loan.getDueDate() == null
                || loan.getIssueDate() == null
                || loan.getDueDate().isBefore(loan.getIssueDate())) {
            throw new ValidationException(
                    "Please provide valid issue and due dates.");
        }

        Book storedBook = bookRepository
                .findBookById(book.getBookId())
                .orElseThrow(() ->
                        new ValidationException(
                                "Book does not exist."));

        if (!storedBook.isAvailable()) {
            throw new ValidationException(
                    "Book is not available.");
        }

        storedBook.setAvailable(false);
        bookRepository.updateBook(storedBook);

        loanRepository.addLoan(loan);

        eventManager.notifyObservers(loan, "BOOK ISSUED");
    }

    public void returnBook(String loanId) {
        Loan loan = loanRepository.findLoanById(loanId)
                .orElseThrow(() ->
                        new ValidationException(
                                "Loan not found: " + loanId));

        if (loan.isReturned()) {
            throw new ValidationException(
                    "Book is already returned.");
        }

        loan.setReturnDate(LocalDate.now());
        loan.getBook().setAvailable(true);

        bookRepository.updateBook(loan.getBook());
        loanRepository.updateLoan(loan);

        eventManager.notifyObservers(loan, "BOOK RETURNED");
    }

    public List<Loan> getAllLoans() {
        return loanRepository.getAllLoans();
    }

    public List<Loan> getActiveLoans() {
        return loanRepository.getActiveLoans();
    }
}
