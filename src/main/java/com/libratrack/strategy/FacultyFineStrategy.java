
package com.libratrack.strategy;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FacultyFineStrategy implements FineCalculationStrategy {

    private static final double DAILY_FINE = 5.0;

    @Override
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (returnDate == null || !returnDate.isAfter(dueDate)) {
            return 0.0;
        }

        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return overdueDays * DAILY_FINE;
    }
}
