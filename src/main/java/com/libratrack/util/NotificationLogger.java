package com.libratrack.util;

import com.libratrack.model.Loan;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NotificationLogger implements LoanObserver {

    private static final Logger LOGGER =
            Logger.getLogger(NotificationLogger.class.getName());

    @Override
    public void onLoanUpdated(Loan loan, String action) {

        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.log(
                    Level.INFO,
                    "Loan Event: {0} | Loan ID: {1} | Book: {2}",
                    new Object[] {
                        action,
                        loan.getLoanId(),
                        loan.getBook().getTitle()
                    }
            );
        }
    }
}
