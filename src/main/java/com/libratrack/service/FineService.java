package com.libratrack.service;

import java.time.LocalDate;

import com.libratrack.strategy.FacultyFineStrategy;
import com.libratrack.strategy.FineCalculationStrategy;
import com.libratrack.strategy.StaffFineStrategy;
import com.libratrack.strategy.StudentFineStrategy;

public class FineService {

    private final FineCalculationStrategy studentStrategy;
    private final FineCalculationStrategy facultyStrategy;
    private final FineCalculationStrategy staffStrategy;

    public FineService() {
        this.studentStrategy = new StudentFineStrategy();
        this.facultyStrategy = new FacultyFineStrategy();
        this.staffStrategy = new StaffFineStrategy();
    }

    public double calculateStudentFine(
            LocalDate dueDate, LocalDate returnDate) {
        return studentStrategy.calculateFine(dueDate, returnDate);
    }

    public double calculateFacultyFine(
            LocalDate dueDate, LocalDate returnDate) {
        return facultyStrategy.calculateFine(dueDate, returnDate);
    }

    public double calculateStaffFine(
            LocalDate dueDate, LocalDate returnDate) {
        return staffStrategy.calculateFine(dueDate, returnDate);
    }
}