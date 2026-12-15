
package com.libratrack.model;

import java.time.LocalDate;

public class Loan {

    private String loanId;
    private Book book;
    private Person borrower;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(String loanId, Book book, Person borrower,
                LocalDate issueDate, LocalDate dueDate) {
        this.loanId = loanId;
        this.book = book;
        this.borrower = borrower;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public String getLoanId() {
        return loanId;
    }

    public Book getBook() {
        return book;
    }

    public Person getBorrower() {
        return borrower;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }
}
