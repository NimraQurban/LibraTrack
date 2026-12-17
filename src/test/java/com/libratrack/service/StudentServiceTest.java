
package com.libratrack.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.exception.StudentNotFoundException;
import com.libratrack.exception.ValidationException;
import com.libratrack.model.Student;
import com.libratrack.repository.StudentRepository;

class StudentServiceTest {

    private StudentRepository studentRepository;
    private StudentService studentService;
    private Student student;

    @BeforeEach
    void setUp() {
        studentRepository = mock(StudentRepository.class);
        studentService = new StudentService(studentRepository);

        student = new Student(
                "P101",
                "Ali",
                "ali@example.com",
                "03001234567",
                "22-SE-101",
                "SE"
        );
    }

    @Test
    void testAddStudentSuccessfully() {
        studentService.addStudent(student);

        verify(studentRepository).addStudent(student);
    }

    @Test
    void testAddNullStudentThrowsException() {
        assertThrows(
                ValidationException.class,
                () -> studentService.addStudent(null)
        );

        verify(studentRepository, never()).addStudent(any());
    }

    @Test
    void testAddStudentWithNullIdThrowsException() {
        Student invalidStudent = new Student(
                null, "Ali", "ali@example.com",
                "03001234567", "22-SE-101", "SE"
        );

        assertThrows(
                ValidationException.class,
                () -> studentService.addStudent(invalidStudent)
        );

        verify(studentRepository, never()).addStudent(any());
    }

    @Test
    void testAddStudentWithBlankIdThrowsException() {
        Student invalidStudent = new Student(
                "   ", "Ali", "ali@example.com",
                "03001234567", "22-SE-101", "SE"
        );

        assertThrows(
                ValidationException.class,
                () -> studentService.addStudent(invalidStudent)
        );

        verify(studentRepository, never()).addStudent(any());
    }

    @Test
    void testAddStudentWithNullNameThrowsException() {
        Student invalidStudent = new Student(
                "P102", null, "ali@example.com",
                "03001234567", "22-SE-102", "SE"
        );

        assertThrows(
                ValidationException.class,
                () -> studentService.addStudent(invalidStudent)
        );

        verify(studentRepository, never()).addStudent(any());
    }

    @Test
    void testAddStudentWithBlankNameThrowsException() {
        Student invalidStudent = new Student(
                "P102", "   ", "ali@example.com",
                "03001234567", "22-SE-102", "SE"
        );

        assertThrows(
                ValidationException.class,
                () -> studentService.addStudent(invalidStudent)
        );

        verify(studentRepository, never()).addStudent(any());
    }

    @Test
    void testGetStudentByIdSuccessfully() {
        when(studentRepository.findStudentById("P101"))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById("P101");

        assertSame(student, result);
        verify(studentRepository).findStudentById("P101");
    }

    @Test
    void testGetStudentByIdNotFound() {
        when(studentRepository.findStudentById("P999"))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById("P999")
        );
    }

    @Test
    void testGetAllStudents() {
        List<Student> students = List.of(student);

        when(studentRepository.getAllStudents())
                .thenReturn(students);

        List<Student> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertSame(student, result.get(0));
        verify(studentRepository).getAllStudents();
    }

    @Test
    void testDeleteStudentSuccessfully() {
        when(studentRepository.findStudentById("P101"))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent("P101");

        verify(studentRepository).findStudentById("P101");
        verify(studentRepository).deleteStudent("P101");
    }

    @Test
    void testDeleteStudentNotFound() {
        when(studentRepository.findStudentById("P999"))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.deleteStudent("P999")
        );

        verify(studentRepository, never()).deleteStudent(any());
    }
}
