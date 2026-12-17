
package com.libratrack.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.model.Faculty;
import com.libratrack.model.Person;
import com.libratrack.model.Staff;
import com.libratrack.model.Student;
import com.libratrack.service.FineService;

class FineControllerTest {

    private FineService fineService;
    private FineController fineController;

    private LocalDate dueDate;
    private LocalDate returnDate;

    @BeforeEach
    void setUp() {
        fineService = mock(FineService.class);
        fineController = new FineController(fineService);

        dueDate = LocalDate.of(2026, 12, 10);
        returnDate = LocalDate.of(2026, 12, 15);
    }

    @Test
    void testCalculateStudentFine() {
        Student student = mock(Student.class);

        when(fineService.calculateStudentFine(dueDate, returnDate))
                .thenReturn(50.0);

        double result = fineController.calculateFine(
                student, dueDate, returnDate);

        assertEquals(50.0, result);
        verify(fineService).calculateStudentFine(dueDate, returnDate);
    }

    @Test
    void testCalculateFacultyFine() {
        Faculty faculty = mock(Faculty.class);

        when(fineService.calculateFacultyFine(dueDate, returnDate))
                .thenReturn(25.0);

        double result = fineController.calculateFine(
                faculty, dueDate, returnDate);

        assertEquals(25.0, result);
        verify(fineService).calculateFacultyFine(dueDate, returnDate);
    }

    @Test
    void testCalculateStaffFine() {
        Staff staff = mock(Staff.class);

        when(fineService.calculateStaffFine(dueDate, returnDate))
                .thenReturn(10.0);

        double result = fineController.calculateFine(
                staff, dueDate, returnDate);

        assertEquals(10.0, result);
        verify(fineService).calculateStaffFine(dueDate, returnDate);
    }

    @Test
    void testCalculateFineForUnsupportedBorrower() {
        Person person = mock(Person.class);

        assertThrows(
                IllegalArgumentException.class,
                () -> fineController.calculateFine(
                        person, dueDate, returnDate)
        );
    }
}
