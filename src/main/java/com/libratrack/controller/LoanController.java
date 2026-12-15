package com.libratrack.controller;

import java.util.List;

import com.libratrack.model.Loan;
import com.libratrack.service.LoanService;

public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    public void issueBook(Loan loan) {
        loanService.issueBook(loan);
    }

    public void returnBook(String loanId) {
        loanService.returnBook(loanId);
    }

    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }

    public List<Loan> getActiveLoans() {
        return loanService.getActiveLoans();
    }
}