package com.libratrack.service;

import com.libratrack.repository.BookRepository;
import com.libratrack.repository.LoanRepository;

public class DashboardService {

    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    public DashboardService(
            BookRepository bookRepository,
            LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
    }

    public int getTotalBooks() {
        return bookRepository.getAllBooks().size();
    }

    public int getAvailableBooks() {
        return (int) bookRepository.getAllBooks().stream()
                .filter(book -> book.isAvailable())
                .count();
    }

    public int getIssuedBooks() {
        return loanRepository.getActiveLoans().size();
    }
}