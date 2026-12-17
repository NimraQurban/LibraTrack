
package com.libratrack.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.model.Student;
import com.libratrack.service.StudentService;

class StudentControllerTest {

    private StudentService studentService;
    private StudentController studentController;

    @BeforeEach
    void setUp() {
        studentService = mock(StudentService.class);
        studentController = new StudentController(studentService);
    }

    @Test
    void testAddStudent() {
        Student student = mock(Student.class);

        studentController.addStudent(student);

        verify(studentService).addStudent(student);
    }

    @Test
    void testSearchStudent() {
        Student student = mock(Student.class);
        when(studentService.getStudentById("S001"))
                .thenReturn(student);

        Student result = studentController.searchStudent("S001");

        assertSame(student, result);
        verify(studentService).getStudentById("S001");
    }

    @Test
    void testGetAllStudents() {
        List<Student> students = List.of(
                mock(Student.class),
                mock(Student.class)
        );

        when(studentService.getAllStudents()).thenReturn(students);

        List<Student> result = studentController.getAllStudents();

        assertEquals(2, result.size());
        assertSame(students, result);
        verify(studentService).getAllStudents();
    }

    @Test
    void testDeleteStudent() {
        studentController.deleteStudent("S001");

        verify(studentService).deleteStudent("S001");
    }
}
