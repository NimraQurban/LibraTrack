
package com.libratrack.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.libratrack.model.Student;

class CsvStudentRepositoryTest {

    @TempDir
    Path tempDir;

    private CsvStudentRepository repository;
    private Path csvFile;

    @BeforeEach
    void setUp() {
        csvFile = tempDir.resolve("students.csv");
        repository = new CsvStudentRepository(csvFile);
    }

    private Student createStudent(String id, String name) {
        return new Student(
                id,
                name,
                "student@example.com",
                "03001234567",
                "BSSE-001",
                "Software Engineering"
        );
    }

    @Test
    void testAddStudent() {
        repository.addStudent(createStudent("S001", "Ali"));

        assertEquals(1, repository.getAllStudents().size());
        assertTrue(repository.findStudentById("S001").isPresent());
    }

    @Test
    void testFindStudentById() {
        repository.addStudent(createStudent("S002", "Ahmed"));

        assertTrue(repository.findStudentById("S002").isPresent());
        assertFalse(repository.findStudentById("S999").isPresent());
    }

    @Test
    void testGetAllStudents() {
        repository.addStudent(createStudent("S001", "Ali"));
        repository.addStudent(createStudent("S002", "Ahmed"));

        assertEquals(2, repository.getAllStudents().size());
    }

    @Test
    void testGetAllStudentsReturnsSeparateList() {
        repository.addStudent(createStudent("S001", "Ali"));

        var students = repository.getAllStudents();
        students.clear();

        assertEquals(1, repository.getAllStudents().size());
    }

    @Test
    void testDeleteStudent() {
        repository.addStudent(createStudent("S001", "Ali"));

        repository.deleteStudent("S001");

        assertTrue(repository.getAllStudents().isEmpty());
        assertFalse(repository.findStudentById("S001").isPresent());
    }

    @Test
    void testStudentPersistenceAfterReload() {
        repository.addStudent(createStudent("S001", "Ali"));

        CsvStudentRepository newRepository =
                new CsvStudentRepository(csvFile);

        assertEquals(1, newRepository.getAllStudents().size());
        assertEquals(
                "Ali",
                newRepository.findStudentById("S001")
                        .orElseThrow().getName()
        );
    }

    @Test
    void testCsvHandlesCommasAndQuotes() {
        repository.addStudent(
                createStudent("S001", "Ali, \"Ahmed\" Khan")
        );

        CsvStudentRepository newRepository =
                new CsvStudentRepository(csvFile);

        assertEquals(
                "Ali, \"Ahmed\" Khan",
                newRepository.findStudentById("S001")
                        .orElseThrow().getName()
        );
    }
}