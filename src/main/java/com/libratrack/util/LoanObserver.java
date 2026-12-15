package com.libratrack.util;

import com.libratrack.model.Loan;

public interface LoanObserver {

    void onLoanUpdated(Loan loan, String action);
}