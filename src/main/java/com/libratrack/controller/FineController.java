
package com.libratrack.controller;

import java.time.LocalDate;

import com.libratrack.model.Faculty;
import com.libratrack.model.Person;
import com.libratrack.model.Staff;
import com.libratrack.model.Student;
import com.libratrack.service.FineService;

public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    public double calculateFine(
            Person borrower,
            LocalDate dueDate,
            LocalDate returnDate) {

        if (borrower instanceof Student) {
            return fineService.calculateStudentFine(
                    dueDate, returnDate);
        }

        if (borrower instanceof Faculty) {
            return fineService.calculateFacultyFine(
                    dueDate, returnDate);
        }

        if (borrower instanceof Staff) {
            return fineService.calculateStaffFine(
                    dueDate, returnDate);
        }

        throw new IllegalArgumentException(
                "Unsupported borrower category.");
    }
}
