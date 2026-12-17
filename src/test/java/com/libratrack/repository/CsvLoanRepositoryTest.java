
package com.libratrack.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.libratrack.model.Book;
import com.libratrack.model.Faculty;
import com.libratrack.model.Loan;
import com.libratrack.model.Person;
import com.libratrack.model.Staff;
import com.libratrack.model.Student;

class CsvLoanRepositoryTest {

    @TempDir
    Path tempDir;

    private CsvLoanRepository repository;
    private Path csvFile;

    private Book book;
    private Student student;
    private Loan loan;

    @BeforeEach
    void setUp() {
        csvFile = tempDir.resolve("loans.csv");
        repository = new CsvLoanRepository(csvFile);

        book = new Book(
                "B101", "Clean Code",
                "Robert Martin", "ISBN101", "Programming");

        student = new Student(
                "P101", "Ali", "ali@example.com",
                "03001234567", "22-SE-101", "SE");

        loan = new Loan(
                "L101", book, student,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 15));
    }

    @Test
    void testAddLoan() {
        repository.addLoan(loan);

        assertEquals(1, repository.getAllLoans().size());
    }

    @Test
    void testFindLoanById() {
        repository.addLoan(loan);

        assertTrue(repository.findLoanById("L101").isPresent());
        assertEquals("L101",
                repository.findLoanById("L101").get().getLoanId());
    }

    @Test
    void testFindLoanByIdNotFound() {
        assertTrue(repository.findLoanById("UNKNOWN").isEmpty());
    }

    @Test
    void testGetAllLoansReturnsCopy() {
        repository.addLoan(loan);

        var result = repository.getAllLoans();
        result.clear();

        assertEquals(1, repository.getAllLoans().size());
    }

    @Test
    void testGetActiveLoans() {
        repository.addLoan(loan);

        assertEquals(1, repository.getActiveLoans().size());
    }

    @Test
    void testReturnedLoanIsNotActive() {
        loan.setReturnDate(LocalDate.of(2026, 12, 10));
        repository.addLoan(loan);

        assertTrue(repository.getActiveLoans().isEmpty());
    }

    @Test
    void testUpdateLoan() {
        repository.addLoan(loan);

        loan.setReturnDate(LocalDate.of(2026, 12, 10));
        repository.updateLoan(loan);

        assertTrue(repository.findLoanById("L101").get().isReturned());
    }

    @Test
    void testPersistenceAfterReload() {
        repository.addLoan(loan);

        CsvLoanRepository reloaded =
                new CsvLoanRepository(csvFile);

        assertEquals(1, reloaded.getAllLoans().size());
        assertEquals("L101",
                reloaded.findLoanById("L101").get().getLoanId());
    }

    @Test
    void testStudentBorrowerPersistence() {
        repository.addLoan(loan);

        CsvLoanRepository reloaded =
                new CsvLoanRepository(csvFile);

        Person borrower =
                reloaded.findLoanById("L101").get().getBorrower();

        assertInstanceOf(Student.class, borrower);
        assertEquals("22-SE-101",
                ((Student) borrower).getRollNumber());
    }

    @Test
    void testFacultyBorrowerPersistence() {
        Faculty faculty = new Faculty(
                "P102", "Sara", "sara@example.com",
                "03001111111", "F101", "Professor");

        Loan facultyLoan = new Loan(
                "L102", book, faculty,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 15));

        repository.addLoan(facultyLoan);

        CsvLoanRepository reloaded =
                new CsvLoanRepository(csvFile);

        Person borrower =
                reloaded.findLoanById("L102").get().getBorrower();

        assertInstanceOf(Faculty.class, borrower);
    }

    @Test
    void testStaffBorrowerPersistence() {
        Staff staff = new Staff(
                "P103", "Ahmed", "ahmed@example.com",
                "03002222222", "S101", "Library");

        Loan staffLoan = new Loan(
                "L103", book, staff,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 15));

        repository.addLoan(staffLoan);

        CsvLoanRepository reloaded =
                new CsvLoanRepository(csvFile);

        Person borrower =
                reloaded.findLoanById("L103").get().getBorrower();

        assertInstanceOf(Staff.class, borrower);
    }

    @Test
    void testReturnedDatePersistence() {
        loan.setReturnDate(LocalDate.of(2026, 12, 10));
        repository.addLoan(loan);

        CsvLoanRepository reloaded =
                new CsvLoanRepository(csvFile);

        assertEquals(
                LocalDate.of(2026, 12, 10),
                reloaded.findLoanById("L101").get().getReturnDate());
    }
}
