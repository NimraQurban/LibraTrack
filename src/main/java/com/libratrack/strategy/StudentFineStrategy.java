
package com.libratrack.strategy;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class StudentFineStrategy implements FineCalculationStrategy {

    private static final double DAILY_FINE = 10.0;

    @Override
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (returnDate == null || !returnDate.isAfter(dueDate)) {
            return 0.0;
        }

        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return overdueDays * DAILY_FINE;
    }
}
