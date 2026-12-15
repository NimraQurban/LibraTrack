package com.libratrack.repository;

import java.util.List;
import java.util.Optional;

import com.libratrack.model.Loan;

public interface LoanRepository {

    void addLoan(Loan loan);

    Optional<Loan> findLoanById(String loanId);

    List<Loan> getAllLoans();

    void updateLoan(Loan loan);

    List<Loan> getActiveLoans();
}