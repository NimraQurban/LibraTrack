
package com.libratrack.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FineServiceTest {

    private FineService fineService;

    @BeforeEach
    void setUp() {
        fineService = new FineService();
    }

    @Test
    void testStudentFine() {
        LocalDate dueDate = LocalDate.of(2026, 12, 10);
        LocalDate returnDate = LocalDate.of(2026, 12, 13);

        assertEquals(
                30.0,
                fineService.calculateStudentFine(dueDate, returnDate),
                0.001
        );
    }

    @Test
    void testFacultyFine() {
        LocalDate dueDate = LocalDate.of(2026, 12, 10);
        LocalDate returnDate = LocalDate.of(2026, 12, 13);

        assertEquals(
                15.0,
                fineService.calculateFacultyFine(dueDate, returnDate),
                0.001
        );
    }

    @Test
    void testStaffFine() {
        LocalDate dueDate = LocalDate.of(2026, 12, 10);
        LocalDate returnDate = LocalDate.of(2026, 12, 13);

        assertEquals(
                6.0,
                fineService.calculateStaffFine(dueDate, returnDate),
                0.001
        );
    }

    @Test
    void testStudentNoFineWhenReturnedOnDueDate() {
        LocalDate dueDate = LocalDate.of(2026, 12, 10);

        assertEquals(
                0.0,
                fineService.calculateStudentFine(dueDate, dueDate),
                0.001
        );
    }

    @Test
    void testFacultyNoFineWhenReturnedEarly() {
        LocalDate dueDate = LocalDate.of(2026, 12, 10);
        LocalDate returnDate = LocalDate.of(2026, 12, 8);

        assertEquals(
                0.0,
                fineService.calculateFacultyFine(dueDate, returnDate),
                0.001
        );
    }

    @Test
    void testStaffNoFineWhenReturnDateIsNull() {
        LocalDate dueDate = LocalDate.of(2026, 12, 10);

        assertEquals(
                0.0,
                fineService.calculateStaffFine(dueDate, null),
                0.001
        );
    }
}
