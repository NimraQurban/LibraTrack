package com.libratrack.util;

import com.libratrack.model.Loan;

public class NotificationLogger implements LoanObserver {

    @Override
    public void onLoanUpdated(Loan loan, String action) {
        System.out.println(
                "Loan Event: " + action
                + " | Loan ID: " + loan.getLoanId()
                + " | Book: " + loan.getBook().getTitle()
        );
    }
}